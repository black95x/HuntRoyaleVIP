HUNT ROYALE VIP – Proyecto Android (companion app) v1.1
=======================================================

Incluye:
- Interfaz negra/dorada.
- Menú flotante de acceso rápido.
- Preferencias locales para llevar seguimiento de skins, héroes y mascotas.
- Temporizador de práctica de 5 minutos.
- Contador persistente de victorias y derrotas.
- Calculadora de daño teórico.
- Datos guardados localmente en SharedPreferences.

IMPORTANTE:
No es una copia modificada de Hunt Royale y no altera el juego original.
No desbloquea contenido del servidor, ni modifica daño, modo dios, monedas,
gemas, compras o protecciones. El seguimiento de colecciones es personal.

COMPILAR APK:
1. Instala Android Studio y JDK 17 en un ordenador.
2. Abre esta carpeta como proyecto Android.
3. Espera a que Gradle sincronice.
4. Selecciona Build > Build Bundle(s) / APK(s) > Build APK(s).
5. El APK de depuración se generará en app/build/outputs/apk/debug/.

Se requiere Android SDK 35. Para el botón flotante, Android solicitará el
permiso "Mostrar sobre otras aplicaciones".


COMPILACIÓN AUTOMÁTICA SIN INSTALAR ANDROID STUDIO:
1. Crea un repositorio nuevo en GitHub.
2. Extrae el ZIP y sube TODO su contenido al repositorio (incluida la carpeta .github).
3. Abre la pestaña Actions del repositorio.
4. Ejecuta el flujo "Build Hunt Royale VIP APK" con Run workflow, o espera al push.
5. Cuando termine correctamente, abre la ejecución y descarga el artefacto
   "HuntRoyaleVIP-debug-apk".
6. Dentro del ZIP descargado estará app-debug.apk. Instálalo en Android.

La compilación automática genera un APK de depuración para pruebas. Para
distribución pública se recomienda generar una versión release firmada con
una clave propia y mantener esa clave privada segura.
