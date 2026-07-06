# TheCheezery_OchoaIvan

Aplicación Android con Kotlin, Jetpack Compose y Room que administra el menú de The Cheezery. La implementación Room vive en la rama `room`.

## Funcionalidades

- Pantalla de bienvenida y menú con el diseño solicitado.
- Navigation Compose entre bienvenida, menú, categorías, alta de productos y combos.
- Persistencia con Room, KSP, corrutinas y DAOs suspendidos.
- Alta y listado de productos.
- Categorías: Hot drinks, Cold drinks, Salties y Sweets.
- Filtro SQL de productos por tipo.
- Tabla de combos y relación muchos-a-muchos `ProductsCombo` con claves foráneas.
- `AppDatabase` singleton y `CheezeryRepository` como fachada de datos.
- Alta de combos seleccionando uno o más productos.
- Listado de combos con sus productos.
- Datos iniciales e imágenes locales para probar la aplicación inmediatamente.

## Verificación

```text
./gradlew assembleDebug
```
