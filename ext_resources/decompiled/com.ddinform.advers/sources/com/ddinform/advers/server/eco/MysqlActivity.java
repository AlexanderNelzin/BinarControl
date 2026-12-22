package com.ddinform.advers.server.eco;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes.dex */
public class MysqlActivity extends AsyncTask<String, String, String> {
    private static final String TAG = "MysqlActivity";
    final String LINK = "https://rds.advers.ru/";
    private final String byActon;
    private final String byId;
    private final String byMode;
    private final Context context;
    String subLink;

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
    }

    public MysqlActivity(Context context, String str, String str2, String str3, String str4) {
        this.context = context;
        this.byActon = str;
        this.byMode = str2;
        this.subLink = str3;
        this.byId = str4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public String doInBackground(String... strArr) {
        if (this.byMode == null) {
            return null;
        }
        try {
            String str = "https://rds.advers.ru/" + this.subLink + "/" + this.byMode;
            StringBuilder sb = new StringBuilder(URLEncoder.encode("id", "UTF-8") + "=" + URLEncoder.encode(this.byId, "UTF-8"));
            for (int i = 0; i < strArr.length; i += 2) {
                sb.append("&");
                sb.append(URLEncoder.encode(strArr[i], "UTF-8"));
                sb.append("=");
                sb.append(URLEncoder.encode(strArr[i + 1], "UTF-8"));
            }
            Log.i("Mysql link", str);
            Log.i("Mysql link + data", str + "/" + ((Object) sb));
            Log.i("Mysql data", sb.toString());
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            uRLConnectionOpenConnection.setDoOutput(true);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(uRLConnectionOpenConnection.getOutputStream());
            outputStreamWriter.write(sb.toString());
            outputStreamWriter.flush();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnectionOpenConnection.getInputStream()));
            StringBuilder sb2 = new StringBuilder();
            String line = bufferedReader.readLine();
            if (line != null) {
                sb2.append(line);
            }
            return sb2.toString();
        } catch (Exception e) {
            return "mysql_error," + (e.getMessage() != null ? e.getMessage() : "");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(String str) {
        Log.i(TAG, "CHECK POST Size string: " + str.getBytes().length + " on link " + this.byMode);
        StringBuilder sb = new StringBuilder("CHECK POST Mysql answer: ");
        sb.append(str);
        Log.i(TAG, sb.toString());
        if (str.getBytes().length <= 200000) {
            Intent intent = new Intent(this.byActon);
            intent.putExtra(this.byMode, str);
            this.context.sendBroadcast(intent);
        }
    }
}
