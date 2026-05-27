
package ServerManagement;

public class cloudserver extends server {
    private String provider;
    private String zonaLayanan;
    
    public cloudserver(int id, String hostname, String ipAddress, String sistemOperasi, int ramMB, String provider, String zonaLayanan) {
        super (id, hostname, ipAddress, sistemOperasi, ramMB);
        this.provider = provider;
        this.zonaLayanan = zonaLayanan;
    }
    
    public void restartInstance() {
        System.out.println("-> Restarting instance " + this.hostname + " via " + this.provider + " di zona " + this.zonaLayanan + "...");
        
    }
    
    public String getKoneksiSSH(String username) {
        return "ssh " + username + "@" + this.ipAddress;
    }
  
}
