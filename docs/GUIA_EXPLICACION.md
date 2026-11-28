# Guía rápida para explicar el código

**Flujo principal (registrar un envío):**
RegistroEnvioPanel (botón) -> EnvioController.registrar() -> OperacionesLogisticaFacade.registrarEnvio()
 1. FabricaServicios.obtener(tipo)  [Abstract Factory] da tarifa, empaque y guía de la modalidad
 2. Se "envuelve" el Envio con los servicios elegidos [Decorator] y se suma empaque, recargo e IGV [Singleton ConfiguracionGlobal]
 3. AlmacenService.reservar() comprueba capacidad (5000 kg)
 4. PagoService.cobrar() simula el cobro
 5. La fábrica crea la GuiaRemision con su Builder
 6. XmlEnvioRepository.guardar() escribe data/envios.xml  [DAO]

**Patrones (qué clase mostrar):**
- Singleton  -> patrones/singleton/ConfiguracionGlobal
- Abstract Factory -> patrones/factory/FabricaServicio + 4 fábricas
- Builder    -> patrones/builder/GuiaRemision.Builder
- Facade     -> patrones/facade/OperacionesLogisticaFacade
- Adapter    -> patrones/adapter/AdaptadorRastreoGps
- Composite  -> patrones/composite/ContenedorCarga (botón "Consolidar en Caja Máster")
- Decorator  -> patrones/decorator/ServicioAdicional + TipoAdicional

**SOLID (ejemplos cortos):**
- SRP: AuthService solo autentica.
- OCP: nuevo servicio = nueva clase + 1 línea en TipoAdicional.
- LSP: Envio, ContenedorCarga y decoradores son ItemEnvio.
- ISP: EnvioConsulta / EnvioEscritura.
- DIP: Main crea las clases concretas; el resto usa interfaces.

**Tip de sustentación:** cada integrante debe poder explicar un patrón y un principio SOLID con su código.
