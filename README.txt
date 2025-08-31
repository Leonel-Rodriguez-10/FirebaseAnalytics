EquiposApi (Java) - Instrucciones rápidas
=========================================

1) Crea un proyecto vacío en Android Studio (Empty Views Activity) o usa el tuyo.
2) Copia la carpeta 'app/src/main/...' de este ZIP en tu proyecto, respetando rutas.
3) AndroidManifest.xml ya incluye los permisos de INTERNET.
4) Añade estas dependencias en app/build.gradle:

   implementation 'com.squareup.retrofit2:retrofit:2.9.0'
   implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
   implementation 'com.squareup.okhttp3:okhttp:4.12.0'
   implementation 'androidx.recyclerview:recyclerview:1.3.2'

5) Sincroniza Gradle. Ejecuta en un emulador Pixel 4a/5 (API 33/34, Google APIs, x86_64).
6) Login -> Home -> elige liga -> verás equipos y marcador.

El token ya está en ApiClient como X-Auth-Token.
