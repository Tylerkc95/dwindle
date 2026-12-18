export default class ItemDTO {
    constructor(userId, projectName, name, progress, tag, action, description) {
        this.userId = userId;
        this.project = projectName;
        this.name = name;
        this.progress = progress;
        this.tag = tag;
        this.action = action;
        this.description = description;
    }
}