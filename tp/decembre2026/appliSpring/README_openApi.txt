https://openapi-converter.com/json-to-yaml permet de convertir une description openapi/json en openapi/yaml
-----

1) POC / prototype fonctionnel en mode "server_first"
2) sur description swagger générée , le lien /appliSpring/v3/api-docs amène à une description json de l'api
-----
via le transformateur https://openapi-converter.com/json-to-yaml on génère une version .yaml de l'api
----
En peaufinant le fichier .yaml , on met en place une première version "contract_first"
---
3) on bascule ensuite sur une suite de développement en mode "contract_first".