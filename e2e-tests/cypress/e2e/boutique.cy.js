describe('Tests E2E - Boutique', () => {

    it('Devrait récupérer la liste des catégories', () => {
        cy.request('/api/categories')
            .its('status')
            .should('eq', 200);
    });

    it('Devrait récupérer les produits d\'une catégorie', () => {
        cy.request('/api/produits?categorieId=1')
            .its('status')
            .should('eq', 200);
    });

    it('Devrait récupérer les détails d\'un produit', () => {
        cy.request('/api/produits/1')
            .its('status')
            .should('eq', 200);
    });

    it('Devrait récupérer les avis d\'un produit', () => {
        cy.request('/api/avis/1')
            .its('status')
            .should('eq', 200);
    });

    it('Parcours complet: catégories -> produits -> avis', () => {
        // Récupérer les catégories
        cy.request('/api/categories').then((response) => {
            expect(response.status).to.eq(200);
            expect(response.body).to.have.length(3);

            // Récupérer les produits de la première catégorie
            cy.request(`/api/produits?categorieId=${response.body[0].id}`).then((prodResponse) => {
                expect(prodResponse.status).to.eq(200);

                if (prodResponse.body.length > 0) {
                    // Récupérer les avis du premier produit
                    cy.request(`/api/avis/${prodResponse.body[0].id}`).then((aviResponse) => {
                        expect(aviResponse.status).to.eq(200);
                    });
                }
            });
        });
    });
});