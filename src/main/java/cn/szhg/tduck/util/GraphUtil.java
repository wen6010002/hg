        if (parentMap.get(node) == null || parentMap.get(node).isEmpty()) {
            result.add(new ArrayList<>(path));
        } else {
            for (String parent : parentMap.get(node)) {
                dfsBuildAllPaths(parent, parentMap, path, result);
            }
        }