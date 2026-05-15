describe('Login inválido', () => {

  it('Deve exibir mensagem de erro', () => {

    cy.visit('https://www.saucedemo.com')

    cy.get('[data-test="username"]')
      .type('locked_out_user')

    cy.get('[data-test="password"]')
      .type('senha_errada')

    cy.get('[data-test="login-button"]')
      .click()

    cy.get('[data-test="error"]')
      .should('be.visible')
  })

})