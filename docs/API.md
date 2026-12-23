# Advers / Бинар — REST API (из декомпилированного приложения)

Источник: декомпилированный APK `com.ddinform.advers` (jadx), пакет `com/ddinform/advers/server/`.

> Документация реконструирована из кода оригинального приложения. Все токены дают
> доступ к управлению вашим отопителем — храните их в секрете.

## HTTP-клиент

| Технология | Роль |
|---|---|
| **Volley** (`com.android.volley`) | все REST-запросы (авторизация + данные) |
| **okhttp3** | только WebSocket (живое состояние / команды) |
| Retrofit | ❌ отсутствует |

Методы Volley (`Request.Method`): `1` = POST, `4` = HEAD, `7` = PATCH.

## Базовые URL

- Основной: `https://rds2.advers.ru`
- WebSocket: `wss://rds2.advers.ru/socket/heaters/state/`

TLS: сертификаты `system` (без pinning), `usesCleartextTraffic="true"`.

## Общие заголовки (каждый Volley-запрос)

```
Access-Control-Allow-Headers: Content-Type
Content-Type: application/json
```

Плюс по назначению:

| Заголовок | Где используется |
|---|---|
| `Pairing: <token>` | все запросы данных (session- или BLE-токен) |
| `ModemSN: <серийник модема>` | авторизация модема |
| `Id: <id>` | session/online (FK модема) |
| `HeaterSN`, `Version`, `VersionBLE` | авторизация BLE-токена |
| `IsService`, `IsOnline` | служебные проверки |
| `Reset: true` | сброс |

Body content-type: `application/json; charset=utf-8`.

## Авторизация / привязка (pairing)

Токены хранятся в SharedPreferences (см. раздел «Хранение токенов»).

1. **`headModemSerialNumberRequest(URL.HEAD_SESSION)`** — HEAD
   - Заголовки: `ModemSN: <serial>`
   - Из заголовков ответа читаются: `IsService` (bool), `Id` (FK модема → `SELECTED_DEVICE` + `FK_MODEM`), `Token` (session), `Denied` (bool)
2. **`headSessionWithFkRequest(URL.HEAD_SESSION)`** — HEAD
   - Заголовки: `Id: <SELECTED_DEVICE>`
   - Ответ `Token` → сохраняется как `HELPER_HTTP_TOKEN_SESSION` (если пусто)
3. **`headTokenWithSerialNumberAndVersionRequest(URL.HEAD_TOKEN)`** — HEAD
   - Заголовки: `HeaterSN`, `Version`, `VersionBLE`
   - Ответ `Id` (FK heater) и `Token` → сохраняется как `HELPER_HTTP_TOKEN_BLE`
4. Все запросы данных далее шлют `Pairing: <token>` (session-токен для Dragonfly, BLE-токен иначе)
5. Коды ответа: `401` → повторная авторизация; `409` → «котёл не найден»

**Текущий клиент BinarControl:** ручной ввод session-токена убран. По сохранённому `Id` он получает/обновляет токен через `HEAD /api/auth/modem_session/` с заголовком `Id` (без `Pairing`), читает `Token` из заголовка ответа, хранит его приватно и передаёт в `Pairing` для `GET /api/heaters/info/`. При пустом токене refresh выполняется перед первым GET, при `401` — один раз перед единственным повтором GET, без циклов. Токены, `Id` и сырые ответы не логируются и не показываются в UI.

`Denied: true` → модем требует подтверждения (диалог «принять/отклонить» на стороне модема).

## Эндпоинты

| Константа | Путь | Назначение |
|---|---|---|
| HEAD_TOKEN | `/api/auth/token/` | авторизация (BLE-токен) |
| HEAD_SESSION | `/api/auth/modem_session/` | авторизация (session-токен) |
| ONLINE | `/api/auth/is_online/` | проверка онлайн |
| HEATER_INFO | `/api/heaters/info/` | **информация о котле** |
| VEHICLES | `/api/heaters/vehicles/` | автомобили |
| HEATER_FORM | `/api/heaters/form/` | форма котла |
| HEATER_PATCH | `/api/heaters/edit/` | PATCH данных котла |
| EVENT_HISTORY | `/api/heaters/event_history/` | история событий |
| GRAPH | `/api/heaters/vt_graphs/` | графики |
| SETTINGS | `/api/settings/` | настройки |
| TIMERS | `/api/timers/` | таймеры |
| PHONES | `/api/parameters/phones/` | телефоны |
| MODEM_VERSIONS | `/api/versions/modem/` | версия модема |
| FIRMWARES | `/api/firmwares/assets/` | прошивки |
| ANNOTATIONS | `/api/settings/annotations/` | аннотации настроек |
| DRAGONFLY_UPDATE | `/api/update/` | обновление |
| DRAGONFLY_UPDATE_RESULT | `/api/update/result` | результат обновления |

## Команды запуска/остановки

WebSocket `wss://…/socket/heaters/state/`:

- Открытие: `{"Id":"<id>"}`
- Команда: `{"Response":{"Command":"<cmd>"}}`
- Значения `Command`:
  - `start_heater` — запуск
  - `stop` — остановка
  - `start_circulation` — циркуляция
  - `get_setpoints`, `get_settings` — чтение
  - `received` — подтверждение
- Также: `{"Response":{"Timezone":"<id>"}}`, `{"Response":{"Setpoints":{"Power":… | {"TempAir":…}}}}`

Стадии (HeaterStages): `blocking`, `circulation`, `ready`, `stop`, `unknown`, `wait`, `work`.

## WebSocket: подтверждено на практике

Проверено живым соединением (см. `docs/ws.json`): команды реально выполняются,
состояние меняется.

### Формат сообщений

**Клиент → сервер** (только `Response`, без `Data`):

```json
{"Response":{"Command":"start_circulation"}}
{"Response":{"Command":"stop"}}
```

**Сервер → клиент** (всегда обёртка `Data` + `Response`):

```json
{"Data":{"Code":200,"Message":"OK"},"Response":{...}}
```

### Поля `Response`

| Поле | Пример | Описание |
|---|---|---|
| `Command` | `"received"` | подтверждение приёма команды |
| `Stage` | `"ready"`, `"circulation"` | текущая стадия |
| `State.Temp_in` | `-6`, `4` | температура, °C (как есть) |
| `State.Voltage` | `122` | напряжение в **десятых вольта**: `122 / 10 = 12.2 В` |
| `Last_activity` | `"2026-12-22 13:41:21"` | время последней активности |
| `Stage_time` | `"2026-12-22 13:41:50"` | время смены стадии |

### Наблюдаемое поведение

- `start_circulation` → `Command:"received"`, затем `Stage:"circulation"`.
- `stop` → `Command:"received"`, затем `Stage:"ready"`.
- `State` пушится сервером и **сам по себе** (без команды) — периодические обновления.
- `{"Response":{"IsOnline":"True"}}` — периодический keepalive/ping.
- В захваченном логе `{"Id":…}` отсутствует — `Id` отправляется при открытии соединения
  (до записи лога) или идёт заголовком рукопожатия.
- Подтверждено физически: `Temp_in` вырос с −6 °C до +4 °C после `start_circulation`.

### Маппинг на UI

| WS-поле | Значение в UI |
|---|---|
| `State.Voltage` | делить на 10 → вольты (порог «зелёный» ≥ 11.8 В) |
| `State.Temp_in` | температура ОЖ, °C |
| `Stage` | режим: `work`/`circulation` → «работает», `ready`/`stop` → «остановлен» |

## Структуры JSON (Dragonfly, Volley JsonObjectRequest)

**Настройки (`setSettings` → `URL.SETTINGS`):**
```json
{
  "air_mode": 0,
  "air_circulation_wait": 0,
  "work_time": 20,
  "preheater_temp": 75,
  "warmup_mode": "auto",
  "warmup_temp": 70,
  "warmup_circulation_wait": 0,
  "circulation_engine": 0,
  "furnace_on": 0,
  "furnace_temp": 85,
  "external_start": 0,
  "engine_start": 0
}
```

**Телефоны (`setPhones`):** `unix`, `phone1..phone5`, `phone_balance`.

**Таймеры (`setFirstTimers`):** `timezone` + массив `{"time": минуты, "days": [mon..sun]}`, плюс `work_time`.

**Графики:** `unix`, `voltage`, `temp1`, `temp2`.

**История:** `unix`, `code`.

## Хранение токенов (для тестирования)

- SharedPreferences `mysettings.xml` → ключ `SELECTED_DEVICE` (id устройства/модема)
- Per-device файл `<SELECTED_DEVICE>.xml` → ключи:
  - `HELPER_HTTP_TOKEN_SESSION` — session-токен (Dragonfly)
  - `HELPER_HTTP_TOKEN_BLE` — BLE-токен
  - `FK_MODEM`, `FK_HEATER` — внешние ключи
  - `HEATER_INFO_*` — данные котла

Путь на устройстве: `/data/data/com.ddinform.advers/shared_prefs/<SELECTED_DEVICE>.xml`

### Извлечение через logcat (проще всего, без root)

Приложение явно логирует токен `Pairing` для **каждого** запроса — 19 мест в
`HelperHttp.java` в формате:

```
PAIRING TOKEN <ДЕЙСТВИЕ>: <token>
```

Примеры строк: `PAIRING TOKEN GET SETTINGS`, `PAIRING TOKEN GET HEATER INFO DRAGONFLY`,
`PAIRING TOKEN GET HEATER INFO BLE`, `PAIRING TOKEN SET TIMERS`, `PAIRING TOKEN SET PHONES` и т.д.

Команда:

```bash
adb logcat -s HelperHttp | grep "PAIRING TOKEN"
```

- `… DRAGONFLY: …` — session-токен (`HELPER_HTTP_TOKEN_SESSION`)
- `… BLE: …` — BLE-токен (`HELPER_HTTP_TOKEN_BLE`)

Токен идёт сразу после двоеточия. Достаточно открыть экран с данными (настройки,
таймеры, графики) — приложение само залогирует токен.

## Проверка вручную (curl / WebSocket)

### REST: проверка токена

```bash
TOKEN="<session-токен из logcat (суффикс DRAGONFLY)>"
curl -i "https://rds2.advers.ru/api/heaters/info/" \
  -H "Content-Type: application/json" \
  -H "Pairing: ${TOKEN}"
```

Только HTTP-код:

```bash
curl -s -o /dev/null -w "%{http_code}\n" "https://rds2.advers.ru/api/heaters/info/" \
  -H "Content-Type: application/json" \
  -H "Pairing: ${TOKEN}"
```

Коды: `200` — токен валиден (в теле JSON с полями котла); `401` — токен протух/неверный
(нужна повторная авторизация); `409` — котёл не найден.

### REST: получение/обновление session-токена по Id

Если сохранённого токена нет или `GET /api/heaters/info/` вернул `401`, выполняется
bodyless `HEAD /api/auth/modem_session/` с заголовком `Id` (без `Pairing`):

```bash
curl -sI "https://rds2.advers.ru/api/auth/modem_session/" \
  -H "Content-Type: application/json" \
  -H "Id: <id модема>"
```

Новый session-токен возвращается в заголовке ответа `Token` при HTTP `200`; `409` —
устройство не найдено. Полученный токен сохраняется и один раз используется в
`Pairing` для повторного `GET /api/heaters/info/`; повторный `401` завершает попытку
ошибкой без новых циклов.

### WebSocket: команда запуска/остановки

Аутентификация WebSocket — по `Id` (FK модема = `SELECTED_DEVICE`), а **не** по
`Pairing`-токену.

```bash
# websocat (интерактивно, строки JSON вводятся построчно)
websocat "wss://rds2.advers.ru/socket/heaters/state/"

# wscat
wscat -c "wss://rds2.advers.ru/socket/heaters/state/"
```

После подключения отправить по порядку:

```json
{"Id":"<id модема>"}
{"Response":{"Command":"start_heater"}}
```

Для остановки — `{"Response":{"Command":"stop"}}`.

> В декомпилированном коде видно только сообщение `{"Id":"<id>"}` при открытии сокета
> и `{"Response":{"Command":"…"}}` для команд. Если сервер требует дополнительные
> заголовки рукопожатия (например, `Origin`), добавь их флагом клиента — в коде
> приложения они не фигурируют.

## Что нужно для полного цикла

| Действие | Что нужно | Где взять |
|---|---|---|
| Все REST-запросы данных (инфо / настройки / таймеры / телефоны / графики) | **session-токен** (заголовок `Pairing`) | автоматически по `Id` через `HEAD /api/auth/modem_session/`; в оригинальном приложении — logcat: `PAIRING TOKEN … DRAGONFLY` |
| Команды запуска/остановки (WebSocket) | **`Id`** = FK модема (сообщение `{"Id":…}`) | заголовок `Id` при привязке или `SELECTED_DEVICE` в `mysettings.xml` |
| Повторная привязка / `is_online` | **`Id`** (+ `ModemSN` для полной авторизации) | то же + серийник модема |
| BLE-устройства | **BLE-токен** | logcat: `PAIRING TOKEN … BLE` |

Для Dragonfly-модема BLE-токен не нужен.
