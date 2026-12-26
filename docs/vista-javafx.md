# Vista JavaFX y conexión de capas

Abrir `src/main/resources/cl/calistrack/view/dashboard.fxml` desde Scene Builder. El CSS está junto al archivo y se carga automáticamente. Dimensiones sugeridas: 1180 × 800. La vista no guarda datos ni necesita un servidor.

## Contrato de la vista
- Registro: fecha, duración, ejercicio, grupo, lista de repeticiones separadas por coma y lastre. `btnNuevaSesion`, `btnAgregarEjercicio`, `btnEliminarEjercicio` y `btnGuardarSesion`.
- Historial: `tblHistorial`, `txtBuscarEjercicio`, `btnActualizarHistorial`, `btnVerSesion`, `btnVerProgreso`.
- Recuperación: `dpFechaRecuperacion`, `txtHorasSueno`, `txtFrecuenciaBpm`, `btnGuardarRecuperacion`, `tblRecuperacion`.
- Importación futura: `btnImportarRegistro`. Debe recibir únicamente registros estructurados y validados. Nunca interpretar texto como SQL.
- Los fx:id permiten asociar @FXML en un controlador. Añadir Controller usando fx:controller o programáticamente cuando exista; por ahora no hay onAction ni controlador para mantener el FXML independiente.

## Arquitectura prevista
JavaFX/FXML (View) → Controller → Service → DAO/Repository → MariaDB local (XAMPP).
No crear filas a partir de texto sin validación; usar PreparedStatement o consultas parametrizadas, secretos fuera de Git, cuenta de DB con permisos mínimos.

## Importación futura del asistente
El asistente recibe un resumen escrito y lo normaliza a un registro privado con fecha, ejercicio, repeticiones, lastre y duración. Si faltan datos pide aclaración o los deja opcionales. El PC importa desde una bandeja privada cuando está conectado, validando esquema y duplicados (ID único de importación); muestra confirmación y errores. No exponer el puerto de MariaDB a Internet, no subir registros ni datos de salud al repositorio. El asistente no tiene integración activa todavía; se implementará después del modelo, la persistencia y el proceso de importación local.
