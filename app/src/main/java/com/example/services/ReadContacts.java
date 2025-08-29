package com.example.services;

import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.IBinder;
import android.provider.ContactsContract;
import android.util.Log;

import androidx.annotation.Nullable;

public class ReadContacts extends Service {

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        var worker = new Thread(new Runnable() {
            @Override
            public void run() {
                readContainer();
            }
        });

        worker.start();

        return START_STICKY;
    }

    private void readContainer() {
        Uri phoneNumbersUri = Uri.parse("content://com.android.contacts/data/phones");

        var contentResolver = getContentResolver();

        var cursor = contentResolver.query(
                phoneNumbersUri,
                null,
                null,
                null,
                null
        );

        String contactNumber = null;
        String contactName = null;

        if (cursor.getCount() > 0) {
            while (cursor.moveToNext()) {
                contactNumber = cursor.getString(cursor.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.NUMBER));
                contactName = cursor.getString(cursor.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME));

                if (contactName != null) {
                    Log.d("[OUT]", contactNumber);
                    Log.d("[OUT]", contactName);
                }
            }
        }
    }
}
