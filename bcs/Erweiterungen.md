# 🟦 5. Optional: JSON Merge Patch oder JSON Patch

Wenn du willst, kann ich dir auch:
A) JSON Merge Patch (RFC 7396)

→ erlaubt { "email": null } = Feld löschen  
→ ideal für REST‑APIs
B) JSON Patch (RFC 6902)

→ erlaubt Operationen wie replace, add, remove

Beispiel:
json

[
{ "op": "replace", "path": "/email", "value": "new@mail.com" }
]

Sag einfach:

    „Merge Patch hinzufügen“

    „JSON Patch hinzufügen“

### 🎯 Fazit

Du hast jetzt:

✔ PATCH‑Endpoint
✔ Partial Update im Service
✔ Null‑Ignore Mapping
✔ Address‑Update integriert
✔ REST‑konform und enterprise‑ready

Wenn du willst, kann ich dir jetzt:

👉 PATCH‑Tests (MockMvc)  
👉 OpenAPI/Swagger‑Dokumentation für PATCH  
👉 Beispiele für Frontend‑Requests

bauen.