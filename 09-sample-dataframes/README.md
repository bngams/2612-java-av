# 09 - Dataframes en Java : Tablesaw et DuckDB

Exemples du lab byte_layers [Les dataframes en Java](https://byte-layers.com/fr/labs/java-dataframes-lab), sur le Fichier des prénoms de l'Insee (3,8 millions de lignes) et le Code officiel géographique.

## Données

Les données ne sont pas dans Git (80 Mo). Pour les télécharger dans `data/` et contrôler leurs empreintes :

```bash
./download-data.sh
```

Source : Insee, [Fichier des prénoms, édition 2023](https://www.insee.fr/fr/statistiques/7633685) et [COG 2026](https://www.insee.fr/fr/information/8740222), Licence Ouverte 2.0.

## Les classes

| Classe | Ce qu'elle montre | pandas |
|---|---|---|
| `Explore` | lecture CSV (séparateur `;`), `structure()`, `first()`, `last()` | `read_csv`, `info()`, `head()`, `tail()` |
| `BirthNames` | chargement réutilisé par les autres : UTF-8, `XXXX`/`XX` manquants, `dpt` en texte (pas de `main`) | `read_csv(dtype=…, na_values=…)` |
| `Top` | filtre `where` + `Selection`, tri, `selectColumns` | `df[mask].sort_values()` |
| `Decades` | colonne calculée (`map`), valeurs manquantes | `df["x"] = …`, `isna().sum()`, `dropna()` |
| `TopNames` | `summarize(...).by(...)`, mesure du temps et du tas | `groupby().sum()` |
| `Trends` | tableau croisé `pivot` | `pivot_table` |
| `Regions` | jointures (`joinOn`), Corse codée `20` contre `2A`/`2B`, export CSV dans `out/` | `merge(how=…)`, `to_csv` |
| `TopNamesSql` | la même question que `TopNames` en SQL, par DuckDB sur le fichier | `duckdb.sql(…)` |
| `Measure` | utilitaire de mesure (pas de `main`) | |

## Lancer

Dans IntelliJ : lancer la classe voulue, avec les options VM `--enable-native-access=ALL-UNNAMED --sun-misc-unsafe-memory-access=allow` pour éviter les avertissements de DuckDB et de Tablesaw sous Java 25.

En ligne de commande (JDK 25 et Maven), depuis ce dossier :

```bash
mvn -q compile exec:exec -Dmain=TopNames
```

Avec un tas de 64 Mo, `TopNames` tombe en `OutOfMemoryError` et `TopNamesSql` passe :

```bash
mvn -q exec:exec -Dmain=TopNames -Dheap=64m
```
