# Carnet de voyage

**Application Android en cours de développement · Java et XML · Projet en binôme à l’EFREI Paris**

Comment garder une trace d’un lieu visité et retrouver ce qui nous a plu ? Le carnet est conçu autour de trois écrans. On part de la liste des destinations, on renseigne un lieu et on retrouve ses souvenirs sur une fiche.

## Où en est l’application ?

| Écran | Travail réalisé | Prochaine étape |
| --- | --- | --- |
| [Mes destinations](app/src/main/res/layout/activity_main.xml) | Affichage du carnet vide, emplacement du dernier pays consulté et bouton d’ajout | Afficher les lieux et ouvrir le formulaire |
| [Ajouter un lieu](app/src/main/res/layout/activity_ajout.xml) | Saisie du nom, du pays, d’une description et d’une note. Contrôle des champs et messages d’erreur | Transmettre le lieu validé à la liste |
| [Détails du lieu](app/src/main/res/layout/activity_detail.xml) | Mise en page avec une image, le pays, la note et le récit de la visite | Afficher les données du lieu sélectionné |

Le modèle [Lieu.java](app/src/main/java/com/example/carnetdevoyage/Lieu.java) prépare cinq destinations d’exemple, dont le mont Fuji et les chutes d’Ekom-Nkam. La navigation entre les écrans et la sauvegarde des lieux restent à réaliser.

## Un exemple de validation

Dans [AjoutActivity.java](app/src/main/java/com/example/carnetdevoyage/AjoutActivity.java), la méthode `verifierFormulaire()` retire les espaces en début et en fin de saisie, puis vérifie chaque champ dans l’ordre. Le premier problème rencontré déclenche un message.

| Saisie dans le formulaire | Résultat attendu |
| --- | --- |
| Nom composé uniquement d’espaces | Demander le nom du lieu |
| Nom, pays et description renseignés, note de 6 | Demander un entier de 1 à 5 |
| Chutes d’Ekom-Nkam, Cameroun, « Balade au pied des cascades », note de 4 | Afficher « Formulaire validé avec succès ! » |

La confirmation indique que les champs sont valides. L’application n’enregistre pas encore le lieu.

## Explorer le projet dans Android Studio

1. Cloner le dépôt avec `git clone https://github.com/KER9528/Projet-Android.git`.
2. Ouvrir le dossier `Projet-Android` dans Android Studio et synchroniser Gradle. La [configuration du module](app/build.gradle.kts) cible le SDK 37 avec un minimum de 24.
3. Pour comparer les trois interfaces, ouvrir les [fichiers XML](app/src/main/res/layout/) en mode **Split** ou **Design**. Les données de la fiche en aperçu servent à la mise en page.
4. Pour suivre le parcours de démarrage, lire [MainActivity.java](app/src/main/java/com/example/carnetdevoyage/MainActivity.java) et le [manifeste](app/src/main/AndroidManifest.xml).

## Équipe

Projet réalisé en binôme par [Kerween](https://github.com/KER9528) et [Pascal](https://github.com/kpsama13) dans le cadre du cours de programmation mobile. Pascal a travaillé sur la liste, le formulaire d’ajout et la fiche de destination.
