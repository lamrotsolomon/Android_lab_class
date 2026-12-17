package com.example.android_lab_class;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHandler extends SQLiteOpenHelper {

    private static final int DB_VERSION = 1;
    private static final String DB_NAME = "contactsManager";
    private static final String CONTACTS_TABLE = "contacts";
    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_PHONE = "phone_number";

    public DatabaseHandler(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String queryCreate = "CREATE TABLE " + CONTACTS_TABLE + "("
                + COL_ID + " INTEGER PRIMARY KEY,"
                + COL_NAME + " TEXT,"
                + COL_PHONE + " TEXT" + ")";
        db.execSQL(queryCreate);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + CONTACTS_TABLE);
        onCreate(db);
    }

    public void addContact(Contact contact) {
        SQLiteDatabase database = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_NAME, contact.getName());
        contentValues.put(COL_PHONE, contact.getPhoneNumber());

        database.insert(CONTACTS_TABLE, null, contentValues);
        database.close();
    }

    public Contact getContact(int contactId) {
        SQLiteDatabase database = this.getReadableDatabase();

        Cursor cursor = database.query(CONTACTS_TABLE,
                new String[]{COL_ID, COL_NAME, COL_PHONE},
                COL_ID + "=?",
                new String[]{String.valueOf(contactId)},
                null, null, null, null);

        Contact contactModel = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                contactModel = new Contact(
                        Integer.parseInt(cursor.getString(0)),
                        cursor.getString(1),
                        cursor.getString(2)
                );
            }
            cursor.close();
        }
        database.close();
        return contactModel;
    }

    public List<Contact> getAllContacts() {
        List<Contact> contactList = new ArrayList<>();
        String fetchQuery = "SELECT * FROM " + CONTACTS_TABLE;

        SQLiteDatabase database = this.getWritableDatabase();
        Cursor cursor = database.rawQuery(fetchQuery, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    Contact item = new Contact();
                    item.setID(Integer.parseInt(cursor.getString(0)));
                    item.setName(cursor.getString(1));
                    item.setPhoneNumber(cursor.getString(2));
                    contactList.add(item);
                } while (cursor.moveToNext());
            }
            cursor.close();
        }
        database.close();
        return contactList;
    }

    public int updateContact(Contact contact) {
        SQLiteDatabase database = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, contact.getName());
        values.put(COL_PHONE, contact.getPhoneNumber());

        int affectedRows = database.update(CONTACTS_TABLE, values, COL_ID + " = ?",
                new String[]{String.valueOf(contact.getID())});
        database.close();
        return affectedRows;
    }

    public int updatedata(String id, String name, String phone) {
        SQLiteDatabase database = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_PHONE, phone);

        int affectedRows = database.update(CONTACTS_TABLE, values, COL_ID + " = ?",
                new String[]{id});
        database.close();
        return affectedRows;
    }

    public void deleteContact(Contact contact) {
        SQLiteDatabase database = this.getWritableDatabase();
        database.delete(CONTACTS_TABLE, COL_ID + " = ?",
                new String[]{String.valueOf(contact.getID())});
        database.close();
    }

    public void deletedata(String id) {
        SQLiteDatabase database = this.getWritableDatabase();
        database.delete(CONTACTS_TABLE, COL_ID + " = ?",
                new String[]{id});
        database.close();
    }

    public int getContactsCount() {
        String countQuery = "SELECT * FROM " + CONTACTS_TABLE;
        SQLiteDatabase database = this.getReadableDatabase();
        Cursor cursor = database.rawQuery(countQuery, null);
        int totalCount = 0;
        if (cursor != null) {
            totalCount = cursor.getCount();
            cursor.close();
        }
        database.close();
        return totalCount;
    }
}
