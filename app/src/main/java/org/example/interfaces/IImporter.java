package org.example.interfaces;

import java.util.List;

public interface IImporter {
    void loadData(String filePath);
    
    void processContent(List<String> content);
}
