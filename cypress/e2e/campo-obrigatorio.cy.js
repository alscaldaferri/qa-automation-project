describe('Campos obrigatórios', () => {

  it('Deve validar campos obrigatórios', () => {

    cy.visit('/')

    cy.get('#login-button').click()

    cy.contains('Epic sadface')
      .should('be.visible')

  })

})