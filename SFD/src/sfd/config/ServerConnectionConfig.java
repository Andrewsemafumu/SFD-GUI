/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sfd.config;

/**
 *
 * @author afoud
 */
public class ServerConnectionConfig {
    private final String serverUrl;
    
    public ServerConnectionConfig() {
        this.serverUrl = "http://52.209.217.152:8080";
    }
    
    public String getServerUrl() {
        return serverUrl;
    }
    
}
