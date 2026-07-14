package com.ads.demo.filesystem;

import io.agentscope.core.agent.RuntimeContext;
import io.agentscope.harness.agent.filesystem.AbstractFilesystem;
import io.agentscope.harness.agent.filesystem.model.*;

import java.util.List;
import java.util.Map;

public class AgentArtsFileSystem implements AbstractFilesystem {
    @Override
    public LsResult ls(RuntimeContext runtimeContext, String path) {
        return null;
    }

    @Override
    public ReadResult read(RuntimeContext runtimeContext, String filePath, int offset, int limit) {
        return null;
    }

    @Override
    public WriteResult write(RuntimeContext runtimeContext, String filePath, String content) {
        return null;
    }

    @Override
    public EditResult edit(RuntimeContext runtimeContext, String filePath, String oldString, String newString, boolean replaceAll) {
        return null;
    }

    @Override
    public GrepResult grep(RuntimeContext runtimeContext, String pattern, String path, String glob) {
        return null;
    }

    @Override
    public GlobResult glob(RuntimeContext runtimeContext, String pattern, String path) {
        return null;
    }

    @Override
    public List<FileUploadResponse> uploadFiles(RuntimeContext runtimeContext, List<Map.Entry<String, byte[]>> files) {
        return List.of();
    }

    @Override
    public List<FileDownloadResponse> downloadFiles(RuntimeContext runtimeContext, List<String> paths) {
        return List.of();
    }

    @Override
    public WriteResult delete(RuntimeContext runtimeContext, String path) {
        return null;
    }

    @Override
    public WriteResult move(RuntimeContext runtimeContext, String fromPath, String toPath) {
        return null;
    }

    @Override
    public boolean exists(RuntimeContext runtimeContext, String path) {
        return false;
    }
}
