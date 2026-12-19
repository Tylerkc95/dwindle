export default class ItemDTO {
  constructor(userId, projectName, name, progress, tag, action, description) {
    this.userId = userId;
    this.projectName = projectName;
    this.name = name;
    this.progress = progress;
    this.tag = tag;
    this.action = action;
    this.description = description;
  }
  isValid() {
    return this.name.trim().length != 0;
  }
}
