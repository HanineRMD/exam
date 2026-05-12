-- Insertion des catégories
INSERT INTO categories (nom) VALUES ('Électronique');
INSERT INTO categories (nom) VALUES ('Vêtements');
INSERT INTO categories (nom) VALUES ('Maison');

-- Insertion des produits pour la catégorie Électronique (id=1)
INSERT INTO produits (nom, prix, stock, categorie_id) VALUES ('Smartphone', 599.99, 50, 1);
INSERT INTO produits (nom, prix, stock, categorie_id) VALUES ('Laptop', 999.99, 30, 1);
INSERT INTO produits (nom, prix, stock, categorie_id) VALUES ('Écouteurs', 89.99, 100, 1);

-- Insertion des produits pour la catégorie Vêtements (id=2)
INSERT INTO produits (nom, prix, stock, categorie_id) VALUES ('T-shirt', 19.99, 200, 2);
INSERT INTO produits (nom, prix, stock, categorie_id) VALUES ('Jean', 49.99, 150, 2);