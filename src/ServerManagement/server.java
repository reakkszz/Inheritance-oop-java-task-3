package ServerManagement;

public class server {
    protected int id;
    protected  String hostname;
    protected String ipAddress;
    protected String sistemOperasi;
    protected int ramMB;
    
    // constructor
    
    public server() {
        this.id = 0;
        this.hostname = "unknown host";
        this.ipAddress = "0.0.0.0";
        this.sistemOperasi = "None";
        this.ramMB = 0;
    }
    public server(int id, String hostname) {
        this.id = 0;
        this.hostname = hostname;
        this.ipAddress = "127.0.0.1";
        this.sistemOperasi = "Ubuntu";
        this.ramMB = 4096;
    }
    
    public server(int id, String hostname, String ipAddress, String sistemOperasi, int ramMB) {
        this.id = id;
        this.hostname = hostname;
        this.ipAddress = ipAddress;
        this.sistemOperasi = sistemOperasi;
        this.ramMB = ramMB;
    }
    
    public void createServer() {
        String sql = "INSERT INTO data_server (id, hostname, ip_address, os, ram) VALUES (" 
                     + this.id + ", '" + this.hostname + "', '" + this.ipAddress + "', '" + this.sistemOperasi + "', " + this.ramMB + ");";
        System.out.println("[SQL] " + sql);
    }

    public String readServer(int idCari) {
        String sql = "SELECT * FROM data_server WHERE id = " + idCari + ";";
        System.out.println("[SQL] " + sql);
        return "Data: ID " + this.id + " | Host: " + this.hostname;
    }

    public void updateRAM(int ramBaru) {
        this.ramMB = ramBaru;
        String sql = "UPDATE data_server SET ram = " + ramBaru + " WHERE id = " + this.id + ";";
        System.out.println("[SQL] " + sql);
    }

    public boolean deleteServer(int idHapus) {
        String sql = "DELETE FROM data_server WHERE id = " + idHapus + ";";
        System.out.println("[SQL] " + sql);
        return this.id == idHapus; 
    }
    
}
