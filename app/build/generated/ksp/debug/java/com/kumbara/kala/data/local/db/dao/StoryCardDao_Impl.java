package com.kumbara.kala.data.local.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.kumbara.kala.data.local.db.entity.StoryCardEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class StoryCardDao_Impl implements StoryCardDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<StoryCardEntity> __insertionAdapterOfStoryCardEntity;

  private final EntityDeletionOrUpdateAdapter<StoryCardEntity> __deletionAdapterOfStoryCardEntity;

  private final EntityDeletionOrUpdateAdapter<StoryCardEntity> __updateAdapterOfStoryCardEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteCardById;

  public StoryCardDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfStoryCardEntity = new EntityInsertionAdapter<StoryCardEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `story_cards` (`id`,`productId`,`benefitText`,`benefitTextKannada`,`artisanName`,`artisanPhone`,`templateId`,`cardImagePath`,`exportedImagePath`,`isEdited`,`fontScale`,`textPositionY`,`createdAt`,`updatedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final StoryCardEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getProductId());
        statement.bindString(3, entity.getBenefitText());
        statement.bindString(4, entity.getBenefitTextKannada());
        statement.bindString(5, entity.getArtisanName());
        statement.bindString(6, entity.getArtisanPhone());
        statement.bindString(7, entity.getTemplateId());
        if (entity.getCardImagePath() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getCardImagePath());
        }
        if (entity.getExportedImagePath() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getExportedImagePath());
        }
        final int _tmp = entity.isEdited() ? 1 : 0;
        statement.bindLong(10, _tmp);
        statement.bindDouble(11, entity.getFontScale());
        statement.bindDouble(12, entity.getTextPositionY());
        statement.bindLong(13, entity.getCreatedAt());
        statement.bindLong(14, entity.getUpdatedAt());
      }
    };
    this.__deletionAdapterOfStoryCardEntity = new EntityDeletionOrUpdateAdapter<StoryCardEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `story_cards` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final StoryCardEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfStoryCardEntity = new EntityDeletionOrUpdateAdapter<StoryCardEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `story_cards` SET `id` = ?,`productId` = ?,`benefitText` = ?,`benefitTextKannada` = ?,`artisanName` = ?,`artisanPhone` = ?,`templateId` = ?,`cardImagePath` = ?,`exportedImagePath` = ?,`isEdited` = ?,`fontScale` = ?,`textPositionY` = ?,`createdAt` = ?,`updatedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final StoryCardEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getProductId());
        statement.bindString(3, entity.getBenefitText());
        statement.bindString(4, entity.getBenefitTextKannada());
        statement.bindString(5, entity.getArtisanName());
        statement.bindString(6, entity.getArtisanPhone());
        statement.bindString(7, entity.getTemplateId());
        if (entity.getCardImagePath() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getCardImagePath());
        }
        if (entity.getExportedImagePath() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getExportedImagePath());
        }
        final int _tmp = entity.isEdited() ? 1 : 0;
        statement.bindLong(10, _tmp);
        statement.bindDouble(11, entity.getFontScale());
        statement.bindDouble(12, entity.getTextPositionY());
        statement.bindLong(13, entity.getCreatedAt());
        statement.bindLong(14, entity.getUpdatedAt());
        statement.bindLong(15, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteCardById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM story_cards WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertCard(final StoryCardEntity card,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfStoryCardEntity.insertAndReturnId(card);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteCard(final StoryCardEntity card,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfStoryCardEntity.handle(card);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateCard(final StoryCardEntity card,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfStoryCardEntity.handle(card);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteCardById(final long id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteCardById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteCardById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<StoryCardEntity>> getAllCards() {
    final String _sql = "SELECT * FROM story_cards ORDER BY updatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"story_cards"}, new Callable<List<StoryCardEntity>>() {
      @Override
      @NonNull
      public List<StoryCardEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfBenefitText = CursorUtil.getColumnIndexOrThrow(_cursor, "benefitText");
          final int _cursorIndexOfBenefitTextKannada = CursorUtil.getColumnIndexOrThrow(_cursor, "benefitTextKannada");
          final int _cursorIndexOfArtisanName = CursorUtil.getColumnIndexOrThrow(_cursor, "artisanName");
          final int _cursorIndexOfArtisanPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "artisanPhone");
          final int _cursorIndexOfTemplateId = CursorUtil.getColumnIndexOrThrow(_cursor, "templateId");
          final int _cursorIndexOfCardImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "cardImagePath");
          final int _cursorIndexOfExportedImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "exportedImagePath");
          final int _cursorIndexOfIsEdited = CursorUtil.getColumnIndexOrThrow(_cursor, "isEdited");
          final int _cursorIndexOfFontScale = CursorUtil.getColumnIndexOrThrow(_cursor, "fontScale");
          final int _cursorIndexOfTextPositionY = CursorUtil.getColumnIndexOrThrow(_cursor, "textPositionY");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<StoryCardEntity> _result = new ArrayList<StoryCardEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final StoryCardEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpProductId;
            _tmpProductId = _cursor.getLong(_cursorIndexOfProductId);
            final String _tmpBenefitText;
            _tmpBenefitText = _cursor.getString(_cursorIndexOfBenefitText);
            final String _tmpBenefitTextKannada;
            _tmpBenefitTextKannada = _cursor.getString(_cursorIndexOfBenefitTextKannada);
            final String _tmpArtisanName;
            _tmpArtisanName = _cursor.getString(_cursorIndexOfArtisanName);
            final String _tmpArtisanPhone;
            _tmpArtisanPhone = _cursor.getString(_cursorIndexOfArtisanPhone);
            final String _tmpTemplateId;
            _tmpTemplateId = _cursor.getString(_cursorIndexOfTemplateId);
            final String _tmpCardImagePath;
            if (_cursor.isNull(_cursorIndexOfCardImagePath)) {
              _tmpCardImagePath = null;
            } else {
              _tmpCardImagePath = _cursor.getString(_cursorIndexOfCardImagePath);
            }
            final String _tmpExportedImagePath;
            if (_cursor.isNull(_cursorIndexOfExportedImagePath)) {
              _tmpExportedImagePath = null;
            } else {
              _tmpExportedImagePath = _cursor.getString(_cursorIndexOfExportedImagePath);
            }
            final boolean _tmpIsEdited;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsEdited);
            _tmpIsEdited = _tmp != 0;
            final float _tmpFontScale;
            _tmpFontScale = _cursor.getFloat(_cursorIndexOfFontScale);
            final float _tmpTextPositionY;
            _tmpTextPositionY = _cursor.getFloat(_cursorIndexOfTextPositionY);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new StoryCardEntity(_tmpId,_tmpProductId,_tmpBenefitText,_tmpBenefitTextKannada,_tmpArtisanName,_tmpArtisanPhone,_tmpTemplateId,_tmpCardImagePath,_tmpExportedImagePath,_tmpIsEdited,_tmpFontScale,_tmpTextPositionY,_tmpCreatedAt,_tmpUpdatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<StoryCardEntity> getCardById(final long id) {
    final String _sql = "SELECT * FROM story_cards WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"story_cards"}, new Callable<StoryCardEntity>() {
      @Override
      @Nullable
      public StoryCardEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfBenefitText = CursorUtil.getColumnIndexOrThrow(_cursor, "benefitText");
          final int _cursorIndexOfBenefitTextKannada = CursorUtil.getColumnIndexOrThrow(_cursor, "benefitTextKannada");
          final int _cursorIndexOfArtisanName = CursorUtil.getColumnIndexOrThrow(_cursor, "artisanName");
          final int _cursorIndexOfArtisanPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "artisanPhone");
          final int _cursorIndexOfTemplateId = CursorUtil.getColumnIndexOrThrow(_cursor, "templateId");
          final int _cursorIndexOfCardImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "cardImagePath");
          final int _cursorIndexOfExportedImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "exportedImagePath");
          final int _cursorIndexOfIsEdited = CursorUtil.getColumnIndexOrThrow(_cursor, "isEdited");
          final int _cursorIndexOfFontScale = CursorUtil.getColumnIndexOrThrow(_cursor, "fontScale");
          final int _cursorIndexOfTextPositionY = CursorUtil.getColumnIndexOrThrow(_cursor, "textPositionY");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final StoryCardEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpProductId;
            _tmpProductId = _cursor.getLong(_cursorIndexOfProductId);
            final String _tmpBenefitText;
            _tmpBenefitText = _cursor.getString(_cursorIndexOfBenefitText);
            final String _tmpBenefitTextKannada;
            _tmpBenefitTextKannada = _cursor.getString(_cursorIndexOfBenefitTextKannada);
            final String _tmpArtisanName;
            _tmpArtisanName = _cursor.getString(_cursorIndexOfArtisanName);
            final String _tmpArtisanPhone;
            _tmpArtisanPhone = _cursor.getString(_cursorIndexOfArtisanPhone);
            final String _tmpTemplateId;
            _tmpTemplateId = _cursor.getString(_cursorIndexOfTemplateId);
            final String _tmpCardImagePath;
            if (_cursor.isNull(_cursorIndexOfCardImagePath)) {
              _tmpCardImagePath = null;
            } else {
              _tmpCardImagePath = _cursor.getString(_cursorIndexOfCardImagePath);
            }
            final String _tmpExportedImagePath;
            if (_cursor.isNull(_cursorIndexOfExportedImagePath)) {
              _tmpExportedImagePath = null;
            } else {
              _tmpExportedImagePath = _cursor.getString(_cursorIndexOfExportedImagePath);
            }
            final boolean _tmpIsEdited;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsEdited);
            _tmpIsEdited = _tmp != 0;
            final float _tmpFontScale;
            _tmpFontScale = _cursor.getFloat(_cursorIndexOfFontScale);
            final float _tmpTextPositionY;
            _tmpTextPositionY = _cursor.getFloat(_cursorIndexOfTextPositionY);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result = new StoryCardEntity(_tmpId,_tmpProductId,_tmpBenefitText,_tmpBenefitTextKannada,_tmpArtisanName,_tmpArtisanPhone,_tmpTemplateId,_tmpCardImagePath,_tmpExportedImagePath,_tmpIsEdited,_tmpFontScale,_tmpTextPositionY,_tmpCreatedAt,_tmpUpdatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getCardByIdOnce(final long id,
      final Continuation<? super StoryCardEntity> $completion) {
    final String _sql = "SELECT * FROM story_cards WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<StoryCardEntity>() {
      @Override
      @Nullable
      public StoryCardEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfBenefitText = CursorUtil.getColumnIndexOrThrow(_cursor, "benefitText");
          final int _cursorIndexOfBenefitTextKannada = CursorUtil.getColumnIndexOrThrow(_cursor, "benefitTextKannada");
          final int _cursorIndexOfArtisanName = CursorUtil.getColumnIndexOrThrow(_cursor, "artisanName");
          final int _cursorIndexOfArtisanPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "artisanPhone");
          final int _cursorIndexOfTemplateId = CursorUtil.getColumnIndexOrThrow(_cursor, "templateId");
          final int _cursorIndexOfCardImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "cardImagePath");
          final int _cursorIndexOfExportedImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "exportedImagePath");
          final int _cursorIndexOfIsEdited = CursorUtil.getColumnIndexOrThrow(_cursor, "isEdited");
          final int _cursorIndexOfFontScale = CursorUtil.getColumnIndexOrThrow(_cursor, "fontScale");
          final int _cursorIndexOfTextPositionY = CursorUtil.getColumnIndexOrThrow(_cursor, "textPositionY");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final StoryCardEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpProductId;
            _tmpProductId = _cursor.getLong(_cursorIndexOfProductId);
            final String _tmpBenefitText;
            _tmpBenefitText = _cursor.getString(_cursorIndexOfBenefitText);
            final String _tmpBenefitTextKannada;
            _tmpBenefitTextKannada = _cursor.getString(_cursorIndexOfBenefitTextKannada);
            final String _tmpArtisanName;
            _tmpArtisanName = _cursor.getString(_cursorIndexOfArtisanName);
            final String _tmpArtisanPhone;
            _tmpArtisanPhone = _cursor.getString(_cursorIndexOfArtisanPhone);
            final String _tmpTemplateId;
            _tmpTemplateId = _cursor.getString(_cursorIndexOfTemplateId);
            final String _tmpCardImagePath;
            if (_cursor.isNull(_cursorIndexOfCardImagePath)) {
              _tmpCardImagePath = null;
            } else {
              _tmpCardImagePath = _cursor.getString(_cursorIndexOfCardImagePath);
            }
            final String _tmpExportedImagePath;
            if (_cursor.isNull(_cursorIndexOfExportedImagePath)) {
              _tmpExportedImagePath = null;
            } else {
              _tmpExportedImagePath = _cursor.getString(_cursorIndexOfExportedImagePath);
            }
            final boolean _tmpIsEdited;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsEdited);
            _tmpIsEdited = _tmp != 0;
            final float _tmpFontScale;
            _tmpFontScale = _cursor.getFloat(_cursorIndexOfFontScale);
            final float _tmpTextPositionY;
            _tmpTextPositionY = _cursor.getFloat(_cursorIndexOfTextPositionY);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result = new StoryCardEntity(_tmpId,_tmpProductId,_tmpBenefitText,_tmpBenefitTextKannada,_tmpArtisanName,_tmpArtisanPhone,_tmpTemplateId,_tmpCardImagePath,_tmpExportedImagePath,_tmpIsEdited,_tmpFontScale,_tmpTextPositionY,_tmpCreatedAt,_tmpUpdatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<StoryCardEntity>> getCardsByProduct(final long productId) {
    final String _sql = "SELECT * FROM story_cards WHERE productId = ? ORDER BY updatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, productId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"story_cards"}, new Callable<List<StoryCardEntity>>() {
      @Override
      @NonNull
      public List<StoryCardEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfBenefitText = CursorUtil.getColumnIndexOrThrow(_cursor, "benefitText");
          final int _cursorIndexOfBenefitTextKannada = CursorUtil.getColumnIndexOrThrow(_cursor, "benefitTextKannada");
          final int _cursorIndexOfArtisanName = CursorUtil.getColumnIndexOrThrow(_cursor, "artisanName");
          final int _cursorIndexOfArtisanPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "artisanPhone");
          final int _cursorIndexOfTemplateId = CursorUtil.getColumnIndexOrThrow(_cursor, "templateId");
          final int _cursorIndexOfCardImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "cardImagePath");
          final int _cursorIndexOfExportedImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "exportedImagePath");
          final int _cursorIndexOfIsEdited = CursorUtil.getColumnIndexOrThrow(_cursor, "isEdited");
          final int _cursorIndexOfFontScale = CursorUtil.getColumnIndexOrThrow(_cursor, "fontScale");
          final int _cursorIndexOfTextPositionY = CursorUtil.getColumnIndexOrThrow(_cursor, "textPositionY");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<StoryCardEntity> _result = new ArrayList<StoryCardEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final StoryCardEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpProductId;
            _tmpProductId = _cursor.getLong(_cursorIndexOfProductId);
            final String _tmpBenefitText;
            _tmpBenefitText = _cursor.getString(_cursorIndexOfBenefitText);
            final String _tmpBenefitTextKannada;
            _tmpBenefitTextKannada = _cursor.getString(_cursorIndexOfBenefitTextKannada);
            final String _tmpArtisanName;
            _tmpArtisanName = _cursor.getString(_cursorIndexOfArtisanName);
            final String _tmpArtisanPhone;
            _tmpArtisanPhone = _cursor.getString(_cursorIndexOfArtisanPhone);
            final String _tmpTemplateId;
            _tmpTemplateId = _cursor.getString(_cursorIndexOfTemplateId);
            final String _tmpCardImagePath;
            if (_cursor.isNull(_cursorIndexOfCardImagePath)) {
              _tmpCardImagePath = null;
            } else {
              _tmpCardImagePath = _cursor.getString(_cursorIndexOfCardImagePath);
            }
            final String _tmpExportedImagePath;
            if (_cursor.isNull(_cursorIndexOfExportedImagePath)) {
              _tmpExportedImagePath = null;
            } else {
              _tmpExportedImagePath = _cursor.getString(_cursorIndexOfExportedImagePath);
            }
            final boolean _tmpIsEdited;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsEdited);
            _tmpIsEdited = _tmp != 0;
            final float _tmpFontScale;
            _tmpFontScale = _cursor.getFloat(_cursorIndexOfFontScale);
            final float _tmpTextPositionY;
            _tmpTextPositionY = _cursor.getFloat(_cursorIndexOfTextPositionY);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new StoryCardEntity(_tmpId,_tmpProductId,_tmpBenefitText,_tmpBenefitTextKannada,_tmpArtisanName,_tmpArtisanPhone,_tmpTemplateId,_tmpCardImagePath,_tmpExportedImagePath,_tmpIsEdited,_tmpFontScale,_tmpTextPositionY,_tmpCreatedAt,_tmpUpdatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<Integer> getCardCount() {
    final String _sql = "SELECT COUNT(*) FROM story_cards";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"story_cards"}, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
