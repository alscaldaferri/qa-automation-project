import LoginPage from '../pageObjects/LoginPage'

describe('Login SauceDemo', () => {

  it('Deve realizar login com sucesso', () => {

    cy.fixture('users').then((dados) => {

      LoginPage.acessarSite()

      LoginPage.preencherUsuario(
        dados.usuario_valido.username
      )

      LoginPage.preencherSenha(
        dados.usuario_valido.password
      )

      LoginPage.clicarLogin()

      cy.url()
        .should('include', '/inventory.html')

    })

  })

})