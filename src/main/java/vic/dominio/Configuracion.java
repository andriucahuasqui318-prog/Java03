package vic.dominio;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Configuracion {
    private String tipoArchivo;
    private String nombreArchivo;
    private String tipoSalida;
    private String nombreArchivoHTML;
    private String tituloVentana;
    private int largoVentana;
    private int altoVentana;

    @JsonProperty("DB_Database")
    private String DB_Database;

    @JsonProperty("DB_User")
    private String DB_User;

    @JsonProperty("DB_Password")
    private String DB_Password;

    public Configuracion() {}

    public Configuracion(String tipoArchivo, String nombreArchivo, String tipoSalida, String nombreArchivoHTML,
                         String tituloVentana, int largoVentana, int altoVentana,
                         String DB_Database, String DB_User, String DB_Password) {
        this.tipoArchivo = tipoArchivo;
        this.nombreArchivo = nombreArchivo;
        this.tipoSalida = tipoSalida;
        this.nombreArchivoHTML = nombreArchivoHTML;
        this.tituloVentana = tituloVentana;
        this.largoVentana = largoVentana;
        this.altoVentana = altoVentana;
        this.DB_Database = DB_Database;
        this.DB_User = DB_User;
        this.DB_Password = DB_Password;
    }

    public String getTipoArchivo() { return tipoArchivo; }
    public void setTipoArchivo(String tipoArchivo) { this.tipoArchivo = tipoArchivo; }

    public String getNombreArchivo() { return nombreArchivo; }
    public void setNombreArchivo(String nombreArchivo) { this.nombreArchivo = nombreArchivo; }

    public String getTipoSalida() { return tipoSalida; }
    public void setTipoSalida(String tipoSalida) { this.tipoSalida = tipoSalida; }

    public String getNombreArchivoHTML() { return nombreArchivoHTML; }
    public void setNombreArchivoHTML(String nombreArchivoHTML) { this.nombreArchivoHTML = nombreArchivoHTML; }

    public String getTituloVentana() { return tituloVentana; }
    public void setTituloVentana(String tituloVentana) { this.tituloVentana = tituloVentana; }

    public int getLargoVentana() { return largoVentana; }
    public void setLargoVentana(int largoVentana) { this.largoVentana = largoVentana; }

    public int getAltoVentana() { return altoVentana; }
    public void setAltoVentana(int altoVentana) { this.altoVentana = altoVentana; }

    public String getDB_Database() { return DB_Database; }
    public void setDB_Database(String DB_Database) { this.DB_Database = DB_Database; }

    public String getDB_User() { return DB_User; }
    public void setDB_User(String DB_User) { this.DB_User = DB_User; }

    public String getDB_Password() { return DB_Password; }
    public void setDB_Password(String DB_Password) { this.DB_Password = DB_Password; }
}

