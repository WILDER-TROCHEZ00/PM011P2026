package com.example.pm011p2026.configuracion;

public class transacciones
{
    //DB NAME
    public static final String dbname = "DBPMO1";

    public static final int dbversion = 1;

    //DB TABLES
    public static final String tbpersons = "personas";

    //TABLE PERSONS FIELD
    public static final String id = "id";
    public static final String nombres = "nombre";
    public static final String apellidos = "apellidos";
    public static final String edad = "edad";
    public static final String correo = "correo";
    public static final String foto = "foto";

    //DDL
    public static final String CreateTablePersons = "CREATE TABLE " + tbpersons + " (" +
            id + " INTEGER PRIMARY KEY AUTOINCREMENT, "+
            nombres + "TEXT, " +
            apellidos + "TEXT, " +
            edad + "INTEGER, " +
            correo + "TEXT, " +
            foto + "TEXT ) ";


    //DDL DROP
    public static final String DropTablePersons = "DROP TABLE IF Exists "+tbpersons;


    //DML
    public static final String SelectTablePersons = "SELECT * FROM "+tbpersons;

}
