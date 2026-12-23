# Advers / Бинар — REST API

Справочник по REST-эндпоинтам, авторизации и WebSocket-сообщениям.

> Токены дают доступ к управлению отопителем — храните их в секрете.

## HTTP-клиент

Binar Control использует OkHttp для REST-запросов и WebSocket-соединения.

## Базовые URL

- Основной: `https://rds2.advers.ru`
- WebSocket: `wss://rds2.advers.ru/socket/heaters/state/`

TLS: сертификаты `system` (без pinning), `usesCleartextTraffic="true"`.

## Общие заголовки REST-запросов

```
Access-Control-Allow-Headers: Content-Type
Content-Type: application/json
```

Плюс по назначению:

| Заголовок | Где используется |
|---|---|
| `Pairing: <session-токен>` | запросы данных |
| `Id: <id модема>` | получение session-токена и подключение WebSocket |

Body content-type: `application/json; charset=utf-8`.

## Авторизация и привязка

Binar Control использует сохранённый в настройках `Id` модема:

1. Если session-токен отсутствует, приложение отправляет `HEAD /api/auth/modem_session/`
   с заголовком `Id` и без `Pairing`.
2. При HTTP `200` токен читается из заголовка ответа `Token` и хранится в закрытом
   хранилище приложения.
3. Для `GET /api/heaters/info/` и других запросов данных токен передаётся в заголовке
   `Pairing`.
4. При `401` токен обновляется один раз, после чего запрос повторяется. `409` означает,
   что устройство не найдено.

Реальные токены, `Id` и сырые ответы не выводятся в логи и не включаются в документацию.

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

## Структуры JSON ответов API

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

## Токены и безопасное хранение

Session-токен получается приложением автоматически по `Id` через
`HEAD /api/auth/modem_session/` и хранится в закрытом хранилище приложения.
Не выводите реальные токены в логи, документацию или систему контроля версий.

## Проверка вручную (curl / WebSocket)

### REST: проверка токена

```bash
TOKEN="<session-токен из защищённого источника>"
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

Аутентификация WebSocket — по `Id` привязанного модема, а **не** по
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

> При открытии WebSocket клиент передаёт `{"Id":"<id>"}`, а команды — в формате
> `{"Response":{"Command":"…"}}`. Дополнительные заголовки рукопожатия (например,
> `Origin`) в текущем клиенте не заданы; добавляйте их только если этого требует сервер.

## Что нужно для полного цикла

| Действие | Что нужно | Где взять |
|---|---|---|
| Все REST-запросы данных (инфо / настройки / таймеры / телефоны / графики) | **session-токен** (заголовок `Pairing`) | автоматически по `Id` через `HEAD /api/auth/modem_session/` |
| Команды запуска/остановки (WebSocket) | **`Id`** идентификатора привязанного модема (сообщение `{"Id":…}`) | значение Id, сохранённое в настройках устройства |
| Повторная привязка / `is_online` | **`Id`** (+ `ModemSN` для полной авторизации) | то же + серийник модема |
| BLE-устройства | Отдельная BLE-авторизация | BLE в текущем приложении не реализован |

Для Dragonfly-модема BLE-токен не нужен.
