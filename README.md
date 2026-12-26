# CalisTrack

Aplicación Java para registrar entrenamientos de calistenia, consultar el historial y analizar el progreso y la recuperación.

> Proyecto en etapa inicial. No es un planificador de rutinas: registra lo que efectivamente se realiza durante las sesiones.

## MVP

- Registrar una sesión con fecha y duración.
- Añadir ejercicios realizados, grupo muscular, repeticiones por serie y lastre opcional.
- Consultar sesiones anteriores y comparar repeticiones entre fechas.
- Validar entradas y realizar pruebas unitarias.

## Modelo de dominio provisional

| Clase | Atributos | Métodos sugeridos |
|---|---|---|
| `SesionEntrenamiento` | `Long id`, `LocalDate fecha`, `int duracionMinutos`, `List<EjercicioRealizado> ejercicios` | `agregarEjercicio()`, `eliminarEjercicio()`, `totalRepeticiones()` |
| `EjercicioRealizado` | `String nombre`, `String grupoMuscular`, `List<Integer> repeticionesPorSerie`, `double lastreKg` | `agregarSerie()`, `totalRepeticiones()`, `mejorSerie()` |
| `RegistroRecuperacion` (futuro) | `LocalDate fecha` (día de despertar), `int minutosSueno`, `Integer frecuenciaCardiacaNocturnaBpm` (opcional) | `horasSueno()`, `actualizarFrecuencia()` |

Una sesión contiene varios ejercicios realizados. No hace falta definir rutinas previamente. La lista de repeticiones deriva el número de series automáticamente. Si más adelante se desea registrar lastre, descansos o RIR por serie, se puede extraer una clase `Serie`.

Ejemplo ficticio: una sesión registra dominadas con repeticiones `[5, 4, 3]`, tres series y doce repeticiones totales.

## Próximas etapas

1. Java POO: clases del dominio, encapsulación, relaciones y tests.
2. Historial local, búsqueda y estadísticas básicas por ejercicio.
3. Interfaz y persistencia; decidir tecnología después de validar necesidades.
4. Registro de sueño y frecuencia cardíaca nocturna; visualización de tendencias descriptivas, no diagnósticos médicos.
5. Seguridad, manejo de datos personales y pruebas automatizadas.

## Privacidad

Este repositorio es público y contiene únicamente código, documentación y ejemplos ficticios. No se deben subir mediciones reales de sueño, pulsaciones, historial personal, credenciales ni bases de datos. Los registros se mantendrán localmente o en almacenamiento privado autorizado. El seguimiento no sustituye una evaluación profesional de salud.

## Cómo colaborar

Crear una rama por ejercicio, validar cambios con pruebas, generar commits descriptivos y revisar mediante pull requests. El objetivo inicial es que el aprendiz implemente y comprenda las clases, no generar toda la aplicación de una sola vez.
