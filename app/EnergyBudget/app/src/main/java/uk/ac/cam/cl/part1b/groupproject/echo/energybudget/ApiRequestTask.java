package uk.ac.cam.cl.part1b.groupproject.echo.energybudget;

import android.os.AsyncTask;
import android.util.Log;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.function.Consumer;

import javax.net.ssl.HttpsURLConnection;

/**
 * Use this the make async requests to energybudget API.
 */
class ApiRequestTask extends AsyncTask<URL, Integer, String> {
    private static final String TAG = "DownloadFilesTask";

    boolean failed = false;
    Consumer<String> onSuccess = null;

    /**
     * @param onSuccess Function to be called on success, with the JSON as a String.
     */
    public ApiRequestTask(Consumer<String> onSuccess) {
        this.onSuccess = onSuccess;
    }

    @Override
    protected String doInBackground(URL... urls) {
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < urls.length && !isCancelled(); i += 1) {
            try {
                HttpsURLConnection urlConnection = (HttpsURLConnection) urls[i].openConnection();

                InputStream in = urlConnection.getInputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(in, "UTF-8"));

                String line;
                while ((line = reader.readLine()) != null) {
                    out.append(line);
                }
            } catch (IOException e) {
                Log.i(TAG, "Failed API request.");
                Log.i(TAG, e.getMessage());
                failed = true;
                break;
            }
        }
        return out.toString();
    }

    @Override
    protected void onProgressUpdate(Integer... progress) {
        // TODO: show some progress
    }

    @Override
    protected void onPostExecute(String result) {
        if (failed) {
            Log.i(TAG, "Failed to download json.");
        } else {
            onSuccess.accept(result);
        }
    }
}
