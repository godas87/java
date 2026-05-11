package com.example.app.component;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.app.resource.exception.ApiException;

@Service
public class CacheComponent {

	@Value("${cache.file.path}")
	private String path;

	@Value("${spring.profiles.active}")
	private String active;
	
	public static final Map<String, Boolean> CACHEMAP = new HashMap<>();
	
	public void setCache(Integer parcela, Boolean is) {
		
		if(active.equals("prod")) {
        	try {
				File file = new File(this.path);
				file.setReadable(true, false);  // readable para todos
				file.setWritable(true, false);  // writable para todos
				file.setExecutable(false, false); // não executável
			} catch (Exception e) {
				e.printStackTrace();
			}
        }  	
		
		if(null == parcela) {
			throw new ApiException("Parcela nula", "Informar id da parcela para emissão", HttpStatus.NOT_ACCEPTABLE.value());
		}
		
		if(CACHEMAP.size() >= 100) {
			updateLastValueCache(parcela);
		}
		
		CACHEMAP.put(parcela.toString(), is);
		writeFileCache();
	}
	
	public Boolean getCache(String key) {
		
		if(CACHEMAP.size() <= 0) {
			readFileCache();
		}
		
		return CACHEMAP.get(key);
	}
	
	private void updateLastValueCache(Integer parcela) {
		String firstKey = CACHEMAP
				.entrySet().stream()
				.findFirst().get().getKey();
		CACHEMAP.remove(firstKey);
	}
	
	private void writeFileCache() {
		File file = new File(path);
		
		BufferedWriter bufferW = null;
		
		try {
			bufferW = new BufferedWriter(new FileWriter(file));
			
			for(Map.Entry<String, Boolean> entry: CACHEMAP.entrySet()) {
				bufferW.write(entry.getKey() + ":" + entry.getValue());
				bufferW.newLine();
			}
			
			bufferW.flush();
			bufferW.close();
		} catch (IOException e) {
			throw new ApiException("Erro ao criar arquivo cache", e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value());
		}
	}
	
	private void readFileCache() {
		BufferedReader bufferR = null;
		
		try {
			File file = new File(path);
			bufferR = new BufferedReader(new FileReader(file));
			bufferR.lines().forEach((str) -> {
				String[] args = str.split(":");
				CACHEMAP.put(args[0], Boolean.parseBoolean(args[1]));
			});
			
			bufferR.close();
		} catch (IOException e) {
			throw new ApiException("Erro ao recuperar o arquivo de Cache", e.getMessage(), HttpStatus.BAD_REQUEST.value());
		}
	}
	
	public Boolean valueLastItem() {
		
		if(CACHEMAP.size() <= 0) {
			readFileCache();
		}
		
		return (Boolean) CACHEMAP.values().toArray()[CACHEMAP.size() - 1];
	}
}
