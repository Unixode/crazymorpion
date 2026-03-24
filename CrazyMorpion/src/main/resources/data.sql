-- Insertion des grilles
INSERT INTO grille (id, taille) VALUES (1, 10);
INSERT INTO grille (id, taille) VALUES (2, 20);

-- Insertion des formes
INSERT INTO cercle (id, nom, couleur, rayon, ligne, colonne) VALUES (1, 'Cercle', 'rouge', 5.0, 0, 0);
INSERT INTO carre (id, nom, couleur, cote, ligne, colonne) VALUES (2, 'Carré', 'bleu', 4.0, 1, 1);
INSERT INTO triangle (id, nom, couleur, base, ligne, colonne) VALUES (3, 'Triangle', 'vert', 6.0, 2, 2);
INSERT INTO rectangle (id, nom, couleur, longueur, largeur, ligne, colonne) VALUES (4, 'Rectangle', 'jaune', 8.0, 4.0, 3, 3);

-- Associations
INSERT INTO grille_formes (grille_id, formes_id) VALUES (1, 1);
INSERT INTO grille_formes (grille_id, formes_id) VALUES (1, 2);
INSERT INTO grille_formes (grille_id, formes_id) VALUES (2, 3);
INSERT INTO grille_formes (grille_id, formes_id) VALUES (2, 4);