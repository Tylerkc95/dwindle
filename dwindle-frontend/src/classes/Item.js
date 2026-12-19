export default class Item {
    constructor(itemId, project, name, progress, tag, action, description) {
        this.itemId = itemId;
        this.project = project;
        this.name = name;
        this.progress = progress;
        this.tag = tag;
        this.action = action;
        this.description = description;
    }
}