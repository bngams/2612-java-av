#!/usr/bin/env bash
# Télécharge les données Insee dans data/ et contrôle leurs empreintes.
# Fichier des prénoms, édition 2023 : https://www.insee.fr/fr/statistiques/7633685
# Code officiel géographique 2026 : https://www.insee.fr/fr/information/8740222
# Licence Ouverte 2.0 (Etalab), source : Insee.
set -euo pipefail
cd "$(dirname "$0")/data"
curl -fsSLO https://www.insee.fr/fr/statistiques/fichier/7633685/dpt2022_csv.zip
curl -fsSLO https://www.insee.fr/fr/statistiques/fichier/8740222/v_departement_2026.csv
curl -fsSLO https://www.insee.fr/fr/statistiques/fichier/8740222/v_region_2026.csv
if command -v sha256sum >/dev/null; then sha256sum -c SHA256SUMS; else shasum -a 256 -c SHA256SUMS; fi
unzip -qo dpt2022_csv.zip
ls -l dpt2022.csv v_departement_2026.csv v_region_2026.csv
