package com.ddinform.advers.server.api;

/* JADX INFO: loaded from: classes.dex */
public class URL {
    public static String URL_SCHEME = "https://";
    public static String LINK = "rds2.advers.ru";
    public static final String SETTINGS = URL_SCHEME + LINK + "/api/settings/";
    public static final String TIMERS = URL_SCHEME + LINK + "/api/timers/";
    public static final String EVENT_HISTORY = URL_SCHEME + LINK + "/api/heaters/event_history/";
    public static final String GRAPH = URL_SCHEME + LINK + "/api/heaters/vt_graphs/";
    public static final String PHONES = URL_SCHEME + LINK + "/api/parameters/phones/";
    public static final String MODEM_VERSIONS = URL_SCHEME + LINK + "/api/versions/modem/";
    public static final String FIRMWARES = URL_SCHEME + LINK + "/api/firmwares/assets/";
    public static final String HEAD_TOKEN = URL_SCHEME + LINK + "/api/auth/token/";
    public static final String HEAD_SESSION = URL_SCHEME + LINK + "/api/auth/modem_session/";
    public static final String VEHICLES = URL_SCHEME + LINK + "/api/heaters/vehicles/";
    public static final String HEATER_INFO = URL_SCHEME + LINK + "/api/heaters/info/";
    public static final String HEATER_FORM = URL_SCHEME + LINK + "/api/heaters/form/";
    public static final String HEATER_PATCH = URL_SCHEME + LINK + "/api/heaters/edit/";
    public static final String ANNOTATIONS = URL_SCHEME + LINK + "/api/settings/annotations/";
    public static String SOCKET_SCHEME = "wss://";
    public static final String WS = SOCKET_SCHEME + LINK + "/socket/heaters/state/";
    public static final String ONLINE = URL_SCHEME + LINK + "/api/auth/is_online/";
    public static final String DRAGONFLY_UPDATE = URL_SCHEME + LINK + "/api/update/";
    public static final String DRAGONFLY_UPDATE_RESULT = URL_SCHEME + LINK + "/api/update/result";
}
