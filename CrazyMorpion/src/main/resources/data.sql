-- Insertion des grilles
INSERT INTO grille_entity (id, taille) VALUES (0, 10);
INSERT INTO grille_entity (id, taille) VALUES (1, 20);

-- Insertion des formes
INSERT INTO form_entity (id, nom, couleur, rayon, cote, base, longueur, largeur, ligne, colonne)
VALUES (0, 'Cercle', 'rouge', 5.0, null, null, null, null, 0, 0);

INSERT INTO form_entity (id, nom, couleur, rayon, cote, base, longueur, largeur, ligne, colonne)
VALUES (1, 'Carré', 'bleu', null, 4.0, null, null, null, 1, 1);

INSERT INTO form_entity (id, nom, couleur, rayon, cote, base, longueur, largeur, ligne, colonne)
VALUES (2, 'Triangle', 'vert', null, null, 6.0, null, null, 2, 2);

INSERT INTO form_entity (id, nom, couleur, rayon, cote, base, longueur, largeur, ligne, colonne)
VALUES (3, 'Rectangle', 'jaune', null, null, null, 8.0, 4.0, 3, 3);

-- Association formes pour grille 1
INSERT INTO grille_entity_formes (grille_entity_id, formes_id) VALUES (0, 0);
INSERT INTO grille_entity_formes (grille_entity_id, formes_id) VALUES (0, 1);

-- Association formes pour grille 2
INSERT INTO grille_entity_formes (grille_entity_id, formes_id) VALUES (1, 2);
INSERT INTO grille_entity_formes (grille_entity_id, formes_id) VALUES (1, 3);