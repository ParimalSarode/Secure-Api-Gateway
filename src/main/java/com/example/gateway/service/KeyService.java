package com.example.gateway.service;
import com.example.gateway.model.*;
import com.example.gateway.repository.*;
import org.springframework.stereotype.Service;
import java.security.*;
import java.util.HexFormat;
@Service
public class KeyService {
 private final ClientRepository clients; private final ApiKeyRepository keys; private final SecureRandom random=new SecureRandom();
 public KeyService(ClientRepository c,ApiKeyRepository k){clients=c;keys=k;}
 public String[] create(String name){
  Client client=clients.save(new Client(name)); byte[] b=new byte[32]; random.nextBytes(b);
  String raw=HexFormat.of().formatHex(b); ApiKey key=keys.save(new ApiKey(client.getId(),hash(raw)));
  return new String[]{client.getId().toString(),key.getId().toString(),raw};
 }
 public ApiKey validate(String raw){if(raw==null||raw.isBlank())return null;return keys.findByKeyHashAndActiveTrue(hash(raw)).orElse(null);}
 public boolean revoke(Long id){return keys.findById(id).map(k->{k.setActive(false);keys.save(k);return true;}).orElse(false);}
 private String hash(String s){
  try{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(s.getBytes(java.nio.charset.StandardCharsets.UTF_8)));}
  catch(Exception e){throw new IllegalStateException(e);}
 }
}
