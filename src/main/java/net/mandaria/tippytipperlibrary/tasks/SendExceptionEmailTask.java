package net.mandaria.tippytipperlibrary.tasks;

import android.content.Context;
import android.os.AsyncTask;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class SendExceptionEmailTask extends AsyncTask<Void, Void, Void> {
    private static String TAG = "TippyTipper";
    private String _application;
    private Context _context;
    private String _debug;
    private String _stacktrace;
    private Exception ex;

    public SendExceptionEmailTask(Context context, String stacktrace, String debug, String application) {
        this._context = context;
        this._stacktrace = stacktrace;
        this._debug = debug;
        this._application = application;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Void doInBackground(Void... unused) {
        DefaultHttpClient httpClient = new DefaultHttpClient();
        HttpPost httpPost = new HttpPost("http://www.bryandenny.com/software/BugReport.aspx");
        List<NameValuePair> nvps = new ArrayList<>();
        nvps.add(new BasicNameValuePair("stacktrace", this._stacktrace));
        nvps.add(new BasicNameValuePair("debug", this._debug));
        nvps.add(new BasicNameValuePair("application", this._application));
        try {
            httpPost.setEntity(new UrlEncodedFormEntity(nvps, "UTF-8"));
            httpClient.execute(httpPost);
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
