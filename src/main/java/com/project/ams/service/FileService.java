package com.project.ams.service;

import com.project.ams.entity.Account;

import java.io.File;
import java.util.List;

public interface FileService {

    void exportAll();

    List<Account> importAll();

    File getExportFile();
}
