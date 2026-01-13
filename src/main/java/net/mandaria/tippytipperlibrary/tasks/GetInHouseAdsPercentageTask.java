package net.mandaria.tippytipperlibrary.tasks;

import android.app.Application;
import android.content.Context;
import android.os.AsyncTask;
import java.util.Locale;
import net.mandaria.tippytipperlibrary.TippyTipperApplication;
import net.mandaria.tippytipperlibrary.activities.Settings;
import org.ksoap2.SoapEnvelope;
import org.ksoap2.serialization.SoapObject;
import org.ksoap2.serialization.SoapPrimitive;
import org.ksoap2.serialization.SoapSerializationEnvelope;
import org.ksoap2.transport.HttpTransportSE;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class GetInHouseAdsPercentageTask extends AsyncTask<Void, Integer, Integer> {
    private static String TAG = "RadioReddit";
    private Application _application;
    private Context _context;
    private Locale _locale;
    private Exception ex;

    public GetInHouseAdsPercentageTask(Application application, Context context, Locale locale) {
        this._context = context;
        this._locale = locale;
        this._application = application;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Integer doInBackground(Void... unused) throws NumberFormatException {
        int inHouseAdsPercentage = -1;
        try {
            int applicationID = TippyTipperApplication.getApplicationID(this._context);
            SoapObject request = new SoapObject("http://www.bryandenny.com/software/android/", "GetInHouseAdsPercentageByApplicationID");
            request.addProperty("applicationID", Integer.valueOf(applicationID));
            SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
            envelope.dotNet = true;
            envelope.setOutputSoapObject(request);
            HttpTransportSE androidHttpTransport = new HttpTransportSE("http://www.bryandenny.com/software/android/service.asmx");
            androidHttpTransport.call("http://www.bryandenny.com/software/android/GetInHouseAdsPercentageByApplicationID", envelope);
            SoapPrimitive result = (SoapPrimitive) envelope.getResponse();
            inHouseAdsPercentage = Integer.parseInt(result.toString());
        } catch (Exception e) {
            this.ex = e;
        }
        return Integer.valueOf(inHouseAdsPercentage);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onProgressUpdate(Integer... item) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(Integer result) {
        if (result.intValue() != -1) {
            Settings.setInHouseAdsPercentage(this._context, result.intValue());
        }
    }
}
