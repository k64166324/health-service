# Contributing to Health Service

## Git Workflow

### Branching Strategy

- **main** - Production-ready code. Stable releases only.
- **dev** - Development branch. All features merge here first.
- **feature/*** - Feature branches (e.g., `feature/add-authentication`)
- **bugfix/*** - Bug fix branches (e.g., `bugfix/fix-null-handling`)
- **hotfix/*** - Emergency fixes for production issues

### Workflow Steps

1. **Start new work**: Create a feature branch from `dev`
   ```bash
   git checkout dev
   git pull origin dev
   git checkout -b feature/your-feature-name
   ```

2. **Make changes**: Code, test, commit frequently
   ```bash
   git add .
   git commit -m "feat: add new feature description"
   ```

3. **Keep updated**: Regularly sync with dev
   ```bash
   git checkout dev
   git pull origin dev
   git checkout feature/your-feature-name
   git rebase dev
   ```

4. **Push your branch**:
   ```bash
   git push -u origin feature/your-feature-name
   ```

5. **Create Pull Request**: On GitHub, create PR from your branch to `dev`

6. **After merge**: Delete feature branch
   ```bash
   git checkout dev
   git pull origin dev
   git branch -d feature/your-feature-name
   ```

### Commit Message Convention

Follow conventional commits:
- `feat:` - New feature
- `fix:` - Bug fix
- `docs:` - Documentation changes
- `refactor:` - Code refactoring
- `test:` - Adding/updating tests
- `chore:` - Maintenance tasks

Examples:
```
feat: add POST /users endpoint
fix: handle null user IDs in getUserById
docs: update API documentation
refactor: simplify error handling logic
```

### Code Review Guidelines

- All changes require review before merging to `dev`
- Test your changes locally before pushing
- Keep PRs focused and reasonably sized
- Update documentation when needed
- Add tests for new functionality

### Release Process

1. Merge `dev` → `main` when ready for release
2. Tag the release: `git tag -a v1.0.0 -m "Release v1.0.0"`
3. Push tags: `git push origin --tags`
4. Create GitHub release with changelog
