//URK23CS1274
package com.mile1.service;

import com.mile1.bean.Student;

public class StudentService {
    
    public int findNumberOfNullMarksArray(Student[] s) {
        int c = 0;
        if (s != null) {
            // Traditional for-loop instead of for-each
            for (int i = 0; i < s.length; i++) {
                if (s[i] != null) {
                    if (s[i].getMarks() == null) {
                        c++;
                    }
                }
            }
        }
        return c;
    }

    public int findNumberOfNullName(Student[] s) {
        int c = 0;
        if (s != null) {
            // Traditional for-loop instead of for-each
            for (int i = 0; i < s.length; i++) {
                if (s[i] != null) {
                    if (s[i].getName() == null) {
                        c++;
                    }
                }
            }
        }
        return c;
    }

    public int findNumberOfNullObjects(Student[] s) {
        int c = 0;
        if (s != null) {
            // Traditional for-loop instead of for-each
            for (int i = 0; i < s.length; i++) {
                if (s[i] == null) {
                    c++;
                }
            }
        }
        return c;
    }
}