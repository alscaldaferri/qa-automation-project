describe('Login inválido', () => {

  it('Deve exibir mensagem de erro ao informar senha incorreta', () => {

    // usar URL completa e atributos data-test para consistência
    cy.visit('https://www.saucedemo.com')

    cy.get('[data-test="username"]').type('standard_user')

    cy.get('[data-test="password"]').type('senhaerrada')

    cy.get('[data-test="login-button"]').click()

    // Captura e loga o texto real do elemento de erro para diagnóstico
    cy.get('[data-test="error"]').should('be.visible').invoke('text').then((text) => {
      cy.log('Erro exibido:', text)
      // Assegura que exista algum texto de erro
      expect(text.trim().length).to.be.greaterThan(0)
    })

  })

})