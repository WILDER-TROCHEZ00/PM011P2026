package com.example.pm011p2026;

import static android.app.ProgressDialog.show;

import android.Manifest;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.pm011p2026.configuracion.SQLiteConexion;
import com.example.pm011p2026.configuracion.transacciones;

public class MainActivity extends AppCompatActivity {

    EditText nombre, apellido, edad, correo;

    ImageView foto;
    VideoView video;
    Button btnagregar, btnfoto, btnvideo;

    static final int REQUEST_CAMERA_PERMISO = 230;
    static final int  REQUEST_IMAGE_CAPTURE = 191;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        nombre = (EditText) findViewById(R.id.nombre);
        apellido = (EditText) findViewById(R.id.apellido);
        edad = (EditText) findViewById(R.id.edad);
        correo = (EditText) findViewById(R.id.correo);
        foto = (ImageView) findViewById(R.id.foto);
        video = (VideoView) findViewById(R.id.video);
        btnagregar = (Button) findViewById(R.id.btnagregar);
        btnfoto = (Button) findViewById(R.id.btnfoto);
        btnvideo = (Button) findViewById(R.id.btnvideo);



        btnagregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Toast.makeText(getApplicationContext(),"Hola",Toast.LENGTH_LONG).show();

               AddPerson();
            }
        });

        btnvideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TomarVideo();
            }
        });

        btnfoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TomarFoto();
            }
        });




    }

    private void TomarFoto()
    {
        if(ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            != PackageManager.PERMISSION_GRANTED)
        {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA},
                    REQUEST_CAMERA_PERMISO);
        }
        else
        {
            AbrirCamara();
        }
    }

    private void TomarVideo()
    {
        Intent intent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(intent, 200);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults, int deviceId) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults, deviceId);

        if(requestCode == REQUEST_CAMERA_PERMISO)
        {
            if( grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)
            {
                AbrirCamara();
            }
            else
            {
                Toast.makeText(getApplicationContext(), "Permiso Denegado" ,
                Toast.LENGTH_LONG).show();
            }
        }
    }

    private void AbrirCamara()
    {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if(intent.resolveActivity(getPackageManager()) != null)
        {
            startActivityForResult(intent, REQUEST_IMAGE_CAPTURE);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK)
        {
            Bundle extras = data.getExtras();
            Bitmap img = (Bitmap) extras.get("data");
            foto.setImageBitmap(img);
        }
        if (requestCode == 200 && resultCode == RESULT_OK)
        {
            Uri videoUri = data.getData();
            video.setVisibility(View.VISIBLE);
            video.setVideoURI(videoUri);
            video.start();
        }
    }

    private void AddPerson()
    {

        try
        {
            SQLiteConexion conexion = new SQLiteConexion(this, transacciones.dbname, null, transacciones.dbversion);
            SQLiteDatabase db = conexion.getWritableDatabase();

            ContentValues valores = new ContentValues();
            valores.put(transacciones.nombres, nombre.getText().toString());
            valores.put(transacciones.apellidos, apellido.getText().toString());
            valores.put(transacciones.edad, edad.getText().toString());
            valores.put(transacciones.correo, correo.getText().toString());
            valores.put(transacciones.foto, "");

            Long resultado = db.insert(transacciones.tbpersons, transacciones.id,valores);

            Toast.makeText(getApplicationContext(), "Registro Ingresado" + resultado.toString(),
            Toast.LENGTH_LONG).show();

            db.close();

            LimpiarPantalla();

        }
        catch (Exception ex) {
            Toast.makeText(getApplicationContext(), "ha ocurrido un error" + ex.getMessage(),
            Toast.LENGTH_LONG).show();

        }


    }

    private void LimpiarPantalla()
    {
       nombre.setText("");
       apellido.setText("");
       edad.setText("");
       correo.setText("");
       nombre.requestFocus();

        // Limpiar la imagen
        foto.setImageDrawable(null);
        // Limpiar el video
        video.stopPlayback();
        video.setVideoURI(null);
        video.setVisibility(View.INVISIBLE);
    }
}