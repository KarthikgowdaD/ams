package com.project.ams.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.ams.entity.Account;
import com.project.ams.repository.AccountRepository;
import com.project.ams.service.FileService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
@AllArgsConstructor
public class FileServiceImpl implements FileService {
    private final ObjectMapper mapper = new ObjectMapper();

    // Default path on server; you can change it or accept path as param in endpoints
    private final File file = new File("accounts_export.json");
    private AccountRepository accountRepository;

    @Override
    public void exportAll()  {

        List<Account> all = accountRepository.findAll();
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, all);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Account> importAll() {
        if (!file.exists()) throw new RuntimeException("Import file not found.");
        List<Account> list = null;
        try {
            list = mapper.readValue(file, new TypeReference<List<Account>>() {});
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        // Option: clear DB before import or merge
        accountRepository.deleteAll();
        return accountRepository.saveAll(list);
    }

    @Override
    public File getExportFile() {
        return file;

    }
}
