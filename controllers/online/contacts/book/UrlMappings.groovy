package online.contacts.book

class UrlMappings {

    static mappings = {
        // URL padrão para controllers e actions
        "/$controller/$action?/$id?(.$format)?" {
            constraints {
                // constraints podem ser adicionadas aqui se necessário
            }
        }

        // Página inicial
        "/"(controller: "dashboard", action: "index")

        // Erros padrão
        "500"(view: '/error')
        "404"(view: '/notFound')
    }
}
