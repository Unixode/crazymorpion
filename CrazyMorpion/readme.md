# Crazy Morpion - Étape 8

## Schéma de la base de données

### Table `form_entity`
| Colonne  | Type   | Description                     |
|----------|--------|---------------------------------|
| id       | Long   | Clé primaire auto-incrémentée   |
| nom      | String | Type de forme (Cercle, Carré..) |
| couleur  | String | Couleur de la forme             |
| rayon    | Double | Rayon                           |
| cote     | Double | Côté                            |
| base     | Double | Base                            |
| longueur | Double | Longueur                        |
| largeur  | Double | Largeur                         |
| ligne    | int    | Position ligne sur la grille    |
| colonne  | int    | Position colonne sur la grille  |

### Table `grille_entity`
| Colonne | Type | Description                    |
|---------|------|--------------------------------|
| id      | Long | Clé primaire auto-incrémentée  |
| taille  | int  | Taille de la grille (10 ou 20) |

### Table `grille_entity_formes` 
| Colonne          | Type | Description          |
|------------------|------|----------------------|
| grille_entity_id | Long | Référence la grille  |
| formes_id        | Long | Référence la forme   |

---

## Accès à la base de données en local

| Paramètre    | Valeur                                        |
|--------------|-----------------------------------------------|
| URL          | jdbc:postgresql://localhost:5432/crazymorpion |
| Utilisateur  | crazyuser                                     |
| Mot de passe | password123                                   |
| Port         | 5432                                          |

---

## Installation du projet

Sur les serveurs, il faut vérifier :

- si java est installer : `java -version`
- si mvn est installer : `mvn --version`
- si postgresSQL est installer : `psql --version`


Récupérer l'IP :`ip a`

Se connecter au serveur en ssh : `ssh uha40@192.4.x.x`

Une fois connecté, je suis les informations ci-dessous.

Lien installer postgreSQL = `https://blog.stephane-robert.info/docs/services/bdd/relationnelles/postgresql/#installation-sur-ubuntu`

Installer postgreSQL sur Linux : `sudo apt install postgresql postgresql-contrib -y`

Vérifier l'installation : `sudo systemctl status postgresql`

Se connecter à PostgreSQL : `sudo -u postgres psql`

Depuis PostgreSQL, je crée un utilisateur : `CREATE USER usertest WITH PASSWORD 'tonmotdepasse';`

Créer la base de données : `CREATE DATABASE crazymorpion OWNER usertest;`

Donner tous les droits à l'utilisateur : `GRANT ALL PRIVILEGES ON DATABASE crazymorpion TO usertest;`

Quitté PostgreSQL : `\q` ou `exit;`

Configuration de postgreSQL pour accepter les connexions depuis l'extérieur :
- Nous devons trouver le fichier de config `postgresql.conf` qui participe à la gestion des connexions externes : `sudo find /etc/postgresql -name "postgresql.config"`
- puis le modifier : `sudo nano /etc/postgresql/.../.../postgresql.conf` et modifier la ligne #listen_addresses = 'localhost' -> 'IP_serveur_API' ← c'est un exemple
- et aussi modifier `pg_hba.conf` qui gère les autorisations de connexions :  `sudo nano /etc/postgresql/.../.../pg_hba.conf` et rajouter à la fin du fichier `host "nom de la bdd" "nom utilisateur" "ip serveur api"/32 md5`
- et enfin redémarrer psotgreSQl : `sudo systemctl restart postgresql`
- Pour vérifier ce qu'il écoute : `sudo -u postgres psql -c "SHOW listen_addresses;"`

Il faut faire pointer l'api vers le serveur distant. 
Et donc remplacer cette ligne : `spring.datasource.url=jdbc:postgresql://10.6.0.9:5432/crazymorpion`
Et bien sûr remplacer par le bon username et mdp

Installer Java 21 sur le serveur api : `sudo apt install openjdk-21-jre-headless -y`

Créer le fichier .jar pour l'envoyer sur le serveur de l'api :
- Pour compiler : `./mvnw clean package -DskipTests`
- Pour envoyer sur un autre serveur en ssh : `scp "nom_du_fichier".jar uha40@ip_serveur_api:~/`

Lancer l'application depuis le serveur api : `java -jar "nom_du_fichier".jar`

Et pour tester dans le terminal : `curl http://ipserveurapi:8080/api/forms` devrait retourner un tableau vide

Pour changer le port de l'api, modifier cette ligne dans application.properties :
`server.port=8080` → remplacer 8080 par le port souhaité
Puis recompiler et renvoyer le JAR sur le serveur.

Si postgreSQL est ne tourne pas : `sudo systemctl start postgresql@17-main`

Connection à la bdd en ssh : `sudo -u postgres psql -d crazymorpion -U theobiellmann`
Voir toutes les tables : \dt

Quitter : \q

Pour le fil rouge : 
- Serveur BDD : 10.6.0.9
- Serveur API : 10.6.0.8