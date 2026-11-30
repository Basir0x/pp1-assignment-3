# Del A: Genomspelningar

Klassdiagrammet ligger i `uml/design.mmd`, och bilden i `uml/design.png`.

## Genomspelning: Godnatt

`Main` har byggt hemmet och kör `godnatt.run(home)`. `Scene.run(Home)` tar åtgärderna i tur och ordning
och anropar `apply(home)` på varje. En åtgärd frågar först hemmet vilka enheter den gäller, antingen
alla i hemmet (`home.devices()`) eller alla i ett rum (`home.devicesInRoom(room)`), och prövar sedan
varje enhet mot sin förmåga.

- `SwitchOff` tar alla enheter och kallar `turnOff()` på dem som är `instanceof Switchable`. Det blir
  lamporna och vägguttaget med kaffebryggaren, eftersom båda är `Switchable`. En åtgärd räcker alltså
  för två av sakerna i Godnatt.
- `SetTemperature(18)` hittar termostaterna med `instanceof TemperatureAdjustable` och kallar
  `setTargetTemperature(18)`.
- `LockAll` hittar låsen med `instanceof Lockable` och kallar `lock()`.
- `ActivateMotion` hittar rörelsesensorn med `instanceof MotionDetectable` och kallar `activate()`.

Ingen åtgärd nämner `Lamp`, `DoorLock` eller någon annan enhet. De känner bara förmågorna och `Home`.
Det gör att Godnatt tar en ny enhetstyp automatiskt, om den har samma förmåga. Det gör också att en
åtgärd som dimmar ett lås inte gör något alls: låset är inte `Dimmable`, så det finns inget att anropa
och antalet påverkade enheter blir noll.

Två metoder fattades i den första skissen. Båda lades till i diagrammet under genomspelningen:
`Home.devices()`, eftersom Godnatt gäller hela hemmet, och `Action.apply(Home)`, som returnerar antalet
påverkade enheter så att `Scene.run` kan summera dem.

## Genomspelning: persiennen

Persiennen blir tre nya filer. Inga gamla klasser behöver ändras.

- `capability/Openable` med `open(int percent)` och `getOpening()`.
- `device/Blind`, som ärver `Device` och realiserar `Openable`. Id, namn och rum får den från `Device`.
- `scene/OpenAll`, som hittar enheterna med `instanceof Openable` och kallar `open(percent)`.

Det håller för att `Scene` bara har en lista med `Action`, för att `Action` bara känner `Home` och
förmågorna, och för att `Home` lagrar allt som `Device`. Klasserna är då öppna för nya enhetstyper men
stängda för ändring. Scenariot "Morgon" sätter jag ihop i `Main` av `OpenAll` och `SwitchOn("Kök")`,
alltså bara nya objekt. `Main` ändrar jag i en egen commit efteråt, som instruktionen säger.

## Ordanalys

| Substantiv | Beslut |
|---|---|
| rum, kök, hall, vardagsrum, sovrum | ett fält `room` på `Device`, inte egna klasser |
| lampa, vägguttag, termostat, dörrlås, rörelsesensor, persienn | en klass var i `device` |
| ljusstyrka, temperatur, batterinivå, öppning | fält med validering, inte klasser |
| scenario, åtgärd | `Scene` respektive `Action` i `scene` |
| hem | `Home` i `home` |
| namn, id | fält på `Device`; id:t skiljer två enheter med samma namn |

| Verb | Beslut |
|---|---|
| tända, släcka | `Switchable.turnOn/turnOff` |
| dimma | `Dimmable.setBrightness` |
| låsa, låsa upp | `Lockable.lock/unlock` |
| ställa in temperatur | `TemperatureAdjustable.setTargetTemperature` |
| aktivera, avaktivera, röra sig | `MotionDetectable.activate/deactivate/detectMotion` |
| se batteri | `BatteryPowered.getBatteryLevel` |
| öppna | `Openable.open` (persiennen) |
| köra scenario, påverka | `Scene.run`, `Action.apply` |
