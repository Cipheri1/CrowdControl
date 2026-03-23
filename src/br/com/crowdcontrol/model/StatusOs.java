
package br.com.crowdcontrol.model;


public enum StatusOs {
    
    PENDENTE("Pendente"),
    EM_ANDAMENTO("Em andamento"),
    CONCLUIDA("Concluída"),
    FINALIZADA("Finalizada");

    private String status;

    StatusOs(String status){
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

}