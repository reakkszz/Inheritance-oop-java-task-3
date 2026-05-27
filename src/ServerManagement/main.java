
package ServerManagement;


public class main {
    public static void main(String[] args) {
        
        server srv1 = new server();
        server srv2 = new server(10, "local-dev-server");
        server srv3 = new server(99, "thebatsserver", "192.168.1.100", "Ubuntu Linux", 2048);

        
        System.out.println("--- TESTING LOCAL SERVER INSTANCE ---");
        srv3.createServer();
        System.out.println(srv3.readServer(99));
        srv3.updateRAM(4096);
        System.out.println("Delete status: " + srv3.deleteServer(99));

        
        cloudserver cloudSrv = new cloudserver(200, "production-web", "34.101.55.12", "Debian", 8192, "Google Cloud", "asia-southeast2");
        
        System.out.println("\n--- TESTING CLOUD SERVER INSTANCE ---");
        cloudSrv.createServer();
        System.out.println(cloudSrv.readServer(200));
        cloudSrv.updateRAM(16384);
        System.out.println("Delete status: " + cloudSrv.deleteServer(200));
        
        // Menjalankan method bawaan cloudserver
        cloudSrv.restartInstance();
        System.out.println("SSH access: " + cloudSrv.getKoneksiSSH("reaksz"));
    }
}

