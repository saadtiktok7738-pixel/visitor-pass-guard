# Resident parking: step-up check

_Working notes for a small project. Still being filled in. The roadmap below is what I intend to do next._

## Where it is at

Asks a resident for a face check only when a risk rule fires, so most sessions are never interrupted. The use case I had in mind: residents confirm themselves at a barrier kiosk when plate reading alone is not enough.

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

## What I learned

- The rules are plain Kotlin on purpose. Read them, they are your policy.
- A match for a different person is a block, not a retry. That is the case the check exists for.
- Do not make the face check the only way out. People with injuries, new glasses or bad light need a fallback.
- A kiosk in a driveway means headlights and rain on the lens. Shield the camera and add a light.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.82 match, 0.55 liveness) are a first guess, not a measurement.

## Next

- [x] Readable risk rules in plain Kotlin
- [ ] Load rules from a JSON file so they can change without a release
- [ ] Add a velocity rule (too many events per hour)
- [ ] Log rule hits for tuning
- [ ] Unit tests for each rule

## Running it

- **SDK:** The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
- **Licence:** Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
- **Build:** Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- **Device:** Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
- **Try it:** Press the two buttons: a small action clears at once, the big one from a new device asks for a face check.

## See also

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.
