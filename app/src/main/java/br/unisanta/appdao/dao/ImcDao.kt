package br.unisanta.appdao.dao
import br.unisanta.appdao.model.Imc

class ImcDao {
    companion object {
        private var imc: Imc? = null
    }

    fun salvar(peso: Double, altura: Double) {
        imc = Imc(peso, altura)

    }

    fun buscar(): Imc? {
        return imc
    }
}
