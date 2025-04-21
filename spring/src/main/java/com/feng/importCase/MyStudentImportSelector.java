package com.feng.importCase;

import org.springframework.context.annotation.ImportSelector;
import org.springframework.core.type.AnnotationMetadata;

/**
 * @version 1.0
 * @Author
 * @Date 2025/4/21 16:29
 * @注释
 */
public class MyStudentImportSelector implements ImportSelector {

    //参数： AnnotationMetadata表示当前被@Import注解给标注的所有注解信息
    @Override
    public String[] selectImports(AnnotationMetadata importingClassMetadata) {
        return new String[]{"com.feng.importCase.Student"};
    }
}
