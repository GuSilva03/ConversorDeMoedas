package modules;

import java.util.Map;

// Esta classe representa a estrutura da resposta JSON da API.
// Os nomes dos atributos devem ser IGUAIS aos nomes das chaves no JSON.
public class ApiResponse {
    private String result;
    private String base_code;
    private Map<String, Double> conversion_rates;

    // Getters para acessar os dados
    public String getResult() {
        return result;
    }

    public String getBase_code() {
        return base_code;
    }

    public Map<String, Double> getConversion_rates() {
        return conversion_rates;
    }
}