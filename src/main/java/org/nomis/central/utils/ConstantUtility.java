package org.nomis.central.utils;

import java.text.SimpleDateFormat;

public class ConstantUtility {

    public static final String TEMP_BASE_DIR = System.getProperty("user.dir");
    public static final String TEMP_BATCH_DIR = TEMP_BASE_DIR + "/batch/temp/";
    public static final String TEMP_SERVER_DIR = TEMP_BASE_DIR + "/server/temp/";
    public static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyyMMddHHmmss");
    public static final String PROCESSED = "Processed";
    public static final String UPLOADED = "Uploaded";

    public static final String PROCESSING = "Processing";

    public static final String ERROR_WHILE_PROCESSING = "Error while processing";
}
