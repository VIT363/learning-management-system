package com.vitzemtsov.learningmanagementsystem.exception;

import lombok.Getter;
import java.util.Set;

@Getter
public class GroupsNotFoundException extends RuntimeException {
    private final Set<Long> missingGroupIds;

    public GroupsNotFoundException(Set<Long> missingGroupIds) {
        super("Some groups were not found: " + missingGroupIds);
        this.missingGroupIds = missingGroupIds;
    }
}
