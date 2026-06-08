package com.ubl.student_mobile;

/**
 * ApiConfig stores the base URL for the PHP REST API used in the lab.
 * Students must change BASE_URL to match their development machine IP.
 *
 * Notes:
 * - If you run the server on the Android emulator, use 10.0.2.2 as the host.
 * - If you run on a physical device on the same Wi-Fi, use your laptop IP (e.g. 192.168.1.100).
 */
public class ApiConfig {

    // Example: Emulator (Android Studio emulator)
    public static final String BASE_URL = "http://10.0.2.2/student_api/api/";

    // If testing on a physical device, comment the emulator URL above and use your laptop IP like:
    // public static final String BASE_URL = "http://192.168.1.100/student_api/api/";

    public static final String CREATE_STUDENT = BASE_URL + "create_student.php";
    public static final String GET_STUDENTS   = BASE_URL + "get_students.php";
}
