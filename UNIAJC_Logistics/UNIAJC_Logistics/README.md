# UNIAJC Logistics Core

Proyecto académico en Java 17 que integra Chain of Responsibility, State, Strategy, Observer y Command.

## Abrir en NetBeans
1. Descomprime `UNIAJC_Logistics.zip`.
2. En NetBeans selecciona **File > Open Project** y elige la carpeta `UNIAJC_Logistics`.
3. Espera a que Maven descargue JUnit.
4. Ejecuta `com.uniajc.logistics.Main`.
5. Para ejecutar las pruebas: clic derecho sobre el proyecto > **Test**.

También puedes compilar desde una terminal con `mvn test`.

## Organización
- `validation`: cadena de validación de pedidos.
- `state`: estados y transiciones del pedido.
- `shipping`: estrategias de envío.
- `observer`: notificaciones y auditoría.
- `command`: operaciones reversibles.
- `model`: datos del pedido.
- `Main.java`: demostración integral.

## Reglas implementadas
- No se permite preparar un pedido sin que esté pagado.
- Solo se cancela desde Pendiente, Pagado o EnPreparacion.
- Enviado no se puede cancelar.
- Entregado es un estado terminal.
- El envío puede cambiarse antes del pago.
- Los cambios de estado exitosos notifican a los observadores.
- Los comandos pueden deshacerse mientras el pedido no haya sido enviado.

## Nota sobre validación
Los `if` utilizados en validadores comprueban reglas del negocio (stock, fraude y cobertura). No seleccionan comportamientos según el tipo de envío ni según el estado del pedido. Esas decisiones se resuelven mediante polimorfismo.
